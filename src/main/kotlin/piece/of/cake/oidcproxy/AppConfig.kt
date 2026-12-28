package piece.of.cake.oidcproxy

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "app")
data class AppConfig (
    val filters: Filters = Filters()
) {
    data class Filters(
        val usernames: List<String> = emptyList()
    )
}
