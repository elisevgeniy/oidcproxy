package piece.of.cake.oidcproxy

import org.springframework.security.oauth2.core.oidc.user.OidcUser
import org.springframework.security.oauth2.core.user.OAuth2User
import org.springframework.stereotype.Service

@Service
class FilterService(
    private val appConfig: AppConfig
) {
    fun validateUsername(username: String): Boolean =
        appConfig.filters.usernames.isEmpty() || appConfig.filters.usernames.contains(username)

    fun validateEmail(username: String): Boolean =
        appConfig.filters.emails.isEmpty() || appConfig.filters.emails.contains(username)

    fun validate(user: OAuth2User): Boolean {
        val oauth2Check = validateUsername(user.name)
        val oidcCheck = (user as? OidcUser)?.let {
            buildList {
                add(validateEmail(user.email ?: ""))
            }.fold(true, { a, b -> a && b })
        } ?: true

        return oauth2Check && oidcCheck
    }
}