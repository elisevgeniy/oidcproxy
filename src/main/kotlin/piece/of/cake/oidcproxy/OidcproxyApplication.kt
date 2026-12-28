package piece.of.cake.oidcproxy

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.boot.runApplication
import org.springframework.context.annotation.Configuration

@Configuration
@SpringBootApplication
@EnableConfigurationProperties(AppConfig::class)
class OidcproxyApplication

fun main(args: Array<String>) {
	runApplication<OidcproxyApplication>(*args)
}
