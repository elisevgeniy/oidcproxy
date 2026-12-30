package piece.of.cake.oidcproxy

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.oauth2.client.oidc.userinfo.OidcReactiveOAuth2UserService
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest
import org.springframework.security.oauth2.client.userinfo.DefaultReactiveOAuth2UserService
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest
import org.springframework.security.oauth2.client.userinfo.ReactiveOAuth2UserService
import org.springframework.security.oauth2.core.OAuth2AuthenticationException
import org.springframework.security.oauth2.core.oidc.user.OidcUser
import org.springframework.security.oauth2.core.user.OAuth2User
import reactor.core.publisher.Mono

@Configuration
class AuthFilterConfig(
    private val appConfig: AppConfig
) {
    fun validateUsername(username: String): Boolean =
        appConfig.filters.usernames.isEmpty() || appConfig.filters.usernames.contains(username)

    @Bean
    fun oauth2UserService(): ReactiveOAuth2UserService<OAuth2UserRequest, OAuth2User> {
        val baseService = DefaultReactiveOAuth2UserService()

        return ReactiveOAuth2UserService { userRequest ->
            baseService.loadUser(userRequest)
                .flatMap { oAuth2User ->
                    val username = oAuth2User.getAttribute("login")
                        ?: oAuth2User.name

                    if (validateUsername(username)) {
                        Mono.just(oAuth2User)
                    } else {
                        Mono.error(OAuth2AuthenticationException("Пользователь '$username' не допущен"))
                    }
                }
        }
    }

    @Bean
    fun oidcUserService(): ReactiveOAuth2UserService<OidcUserRequest, OidcUser> {
        val baseService = OidcReactiveOAuth2UserService()

        return ReactiveOAuth2UserService { userRequest ->
            baseService.loadUser(userRequest)
                .flatMap { oidcUser ->
                    val username = oidcUser.getAttribute<String>("preferred_username")
                        ?: oidcUser.name

                    if (validateUsername(username)) {
                        Mono.just(oidcUser)
                    } else {
                        Mono.error(OAuth2AuthenticationException("Пользователь '$username' не в белом списке"))
                    }
                }
        }
    }
}