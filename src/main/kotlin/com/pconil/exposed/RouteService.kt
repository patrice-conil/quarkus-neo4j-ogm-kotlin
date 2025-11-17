package com.pconil.exposed

import com.pconil.neo4j.Repository
import com.pconil.neo4j.Route
import com.pconil.neo4j.Sandbox
import jakarta.enterprise.context.ApplicationScoped
import jakarta.ws.rs.Path
import java.net.URI

@ApplicationScoped
class RouteService(
    private val repository: Repository,
) {
    fun create(uiRoute: UIRoute): UIRoute? {
        return toUIRoute(repository.createRoute(toRoute(uiRoute)))
    }

   fun update(uiRoute: UIRoute) {
       repository.updateRoute(toRoute(uiRoute))
    }

   fun delete(path: String): UIRoute? {
        return toUIRoute(repository.deleteRoute(path))
    }

   fun findAllRoutes(): List<UIRoute> {
        return repository.findAllRoutes().map { toUIRoute(it)!! }
    }

   fun deleteAll(): String {
        return repository.deleteAll()
    }

    fun toUIRoute(route: Route?): UIRoute? {
        return route?.let {
            UIRoute(
                route.path,
                route.api.name
            )
        }
    }

    fun toRoute(uiRoute: UIRoute): Route {
        return (repository.findRouteByPath(uiRoute.path) ?: Route()).apply {
            path = uiRoute.path
            this.api = repository.findApiByName(uiRoute.apiName)!!
        }
    }
}
