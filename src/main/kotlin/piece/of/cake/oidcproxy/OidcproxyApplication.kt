package piece.of.cake.oidcproxy

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.annotation.Configuration

@Configuration
@SpringBootApplication
class OidcproxyApplication

fun main(args: Array<String>) {
	runApplication<OidcproxyApplication>(*args)
}
