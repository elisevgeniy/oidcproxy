package piece.of.cake.oidcproxy

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity
import org.springframework.security.config.oauth2.client.CommonOAuth2Provider
import org.springframework.security.config.web.server.ServerHttpSecurity
import org.springframework.security.config.web.server.invoke
import org.springframework.security.oauth2.client.registration.ClientRegistration
import org.springframework.security.oauth2.client.registration.ClientRegistrations
import org.springframework.security.oauth2.client.registration.InMemoryReactiveClientRegistrationRepository
import org.springframework.security.oauth2.client.registration.ReactiveClientRegistrationRepository
import org.springframework.security.web.server.SecurityWebFilterChain

@Configuration
@EnableWebFluxSecurity
class SecurityConfig(
    private val appConfig: AppConfig
) {

    @Bean
    fun securityFilterChain(http: ServerHttpSecurity): SecurityWebFilterChain {
        return http {
            authorizeExchange {
                authorize(anyExchange, authenticated)
            }
            oauth2Login {
                clientRegistrationRepository = clientRegistrations()
            }
        }
    }

    @Bean
    fun clientRegistrations(): ReactiveClientRegistrationRepository {
        fun resolveProvider(): ClientRegistration.Builder {

            // Стандартные провайдеры
            CommonOAuth2Provider.entries.firstOrNull { it.name == appConfig.provider.name.uppercase() }
                ?.getBuilder(appConfig.provider.name)
                ?.let { return it }

            // Конфигурация на основе issuerUri
            appConfig.provider.issuerUri?.let { ClientRegistrations.fromIssuerLocation(it) }
                ?.let { return it }

            // Конфигурация на основе env
            return ClientRegistration.withRegistrationId(appConfig.provider.name)
                .issuerUri(appConfig.provider.issuerUri)
                .authorizationUri(appConfig.provider.authorizationUri)
                .tokenUri(appConfig.provider.tokenUri)
                .scope(appConfig.provider.scope)
                .jwkSetUri(appConfig.provider.jwkSetUri)
                .userInfoUri(appConfig.provider.userInfoUri)
                .userNameAttributeName(appConfig.provider.usernameAttributeName)
        }

        val registration = resolveProvider()
            .clientId(appConfig.provider.clientId)
            .clientSecret(appConfig.provider.clientSecret)
            .build()

        return InMemoryReactiveClientRegistrationRepository(registration)
    }
}