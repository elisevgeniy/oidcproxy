package piece.of.cake.oidcproxy

import org.springframework.core.env.Environment
import org.springframework.stereotype.Component

@Component
class AppConfig (
    env: Environment,
) {
    val provider: Provider = Provider (
        name = env.getProperty("PROVIDER") ?: error("Не задан PROVIDER"),
        clientId = env.getProperty("PROVIDER_CLIENT_ID") ?: error("Не задан PROVIDER_CLIENT_ID"),
        clientSecret = env.getProperty("PROVIDER_CLIENT_SECRET") ?: error("Не задан PROVIDER_CLIENT_SECRET"),
        scope = env.getProperty("PROVIDER_SCOPE", ""),
        authorizationUri = env.getProperty("PROVIDER_SCOPE", ""),
        tokenUri = env.getProperty("PROVIDER_TOKEN_URL", ""),
        jwkSetUri = env.getProperty("PROVIDER_JWK_SET_URL", ""),
        issuerUri = env.getProperty("PROVIDER_ISSUER_URL", ""),
        userInfoUri = env.getProperty("PROVIDER_USERINFO_URL", ""),
        userNameAttributeName = env.getProperty("PROVIDER_USER_NAME_ATTRIBUTE_NAME", ""),
    )

    val filters: Filters = Filters(
        usernames = env.getProperty("FILTER_USERNAME","").split(",",";").map { it.trim() },
        emails = env.getProperty("FILTER_EMAIL","").split(",",";").map { it.trim() },
        groups = env.getProperty("FILTER_GROUP","").split(",",";").map { it.trim() },
    )
    data class Provider(
        val name: String,
        val clientId: String,
        val clientSecret: String,
        val scope: String = "",
        val authorizationUri: String?,
        val tokenUri: String = "",
        val jwkSetUri: String?,
        val issuerUri: String?,
        val userInfoUri: String?,
        val userNameAttributeName: String?,
    )

    data class Filters(
        val usernames: List<String> = emptyList(),
        val emails: List<String> = emptyList(),
        val groups: List<String> = emptyList(),
    )
}
