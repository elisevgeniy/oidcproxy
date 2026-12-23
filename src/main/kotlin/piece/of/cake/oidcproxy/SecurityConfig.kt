package piece.of.cake.oidcproxy

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.HttpStatus
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity
import org.springframework.security.config.web.server.ServerHttpSecurity
import org.springframework.security.web.server.SecurityWebFilterChain
import org.springframework.security.web.server.authentication.HttpStatusServerEntryPoint


@Configuration
@EnableWebFluxSecurity
class SecurityConfig {

    @Bean
    @Throws(Exception::class)
    fun securityFilterChain(http: ServerHttpSecurity): SecurityWebFilterChain? {
        http.authorizeExchange { it ->
            it.pathMatchers("/error").permitAll()
                .anyExchange().authenticated()
        }
            .securityMatcher { it ->
                it.o
            }
            .exceptionHandling { e ->
                e.authenticationEntryPoint(HttpStatusServerEntryPoint(HttpStatus.UNAUTHORIZED))
            }
        return http.build()
    }
}