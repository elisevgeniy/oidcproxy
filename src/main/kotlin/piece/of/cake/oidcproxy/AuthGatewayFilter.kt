package piece.of.cake.oidcproxy

import org.springframework.cloud.gateway.filter.GatewayFilterChain
import org.springframework.cloud.gateway.filter.GlobalFilter
import org.springframework.core.Ordered
import org.springframework.security.core.AuthenticationException
import org.springframework.security.core.context.ReactiveSecurityContextHolder
import org.springframework.security.oauth2.core.OAuth2AuthenticationException
import org.springframework.security.oauth2.core.user.OAuth2User
import org.springframework.stereotype.Component
import org.springframework.web.server.ServerWebExchange
import reactor.core.publisher.Mono

@Component
class AuthGatewayFilter (
    private val validaService: FilterService
): GlobalFilter, Ordered {
    override fun filter(
        exchange: ServerWebExchange,
        chain: GatewayFilterChain
    ): Mono<Void> {
        ReactiveSecurityContextHolder.getContext()
            .mapNotNull { it.authentication }
            .filter { it.isAuthenticated && it.principal is OAuth2User }
            .map { it.principal as OAuth2User }
            .flatMap { oauth2User ->

                if (validaService.validate(oauth2User))
                    chain.filter(exchange)
                else throw OAuth2AuthenticationException("Пользователь не допущен")
            }
        throw OAuth2AuthenticationException("Пользователь не допущен")
    }

    override fun getOrder(): Int = 0
}