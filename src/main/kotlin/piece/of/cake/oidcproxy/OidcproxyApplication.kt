package piece.of.cake.oidcproxy

import org.springframework.boot.autoconfigure.EnableAutoConfiguration
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class OidcproxyApplication

fun main(args: Array<String>) {
	runApplication<OidcproxyApplication>(*args)
}
