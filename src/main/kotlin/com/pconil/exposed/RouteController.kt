package com.pconil.exposed

import jakarta.enterprise.context.ApplicationScoped
import jakarta.ws.rs.Consumes
import jakarta.ws.rs.DELETE
import jakarta.ws.rs.GET
import jakarta.ws.rs.POST
import jakarta.ws.rs.PUT
import jakarta.ws.rs.Path
import jakarta.ws.rs.PathParam
import jakarta.ws.rs.Produces
import jakarta.ws.rs.core.Response
import org.jboss.resteasy.reactive.RestResponse
import org.jboss.resteasy.reactive.server.ServerExceptionMapper

@ApplicationScoped
@Path("/admin/routes")
class RouteController(val routeService: RouteService) {

    @POST
    @Consumes("application/json")
    @Produces("application/json")
    fun create(uiRoute: UIRoute): UIRoute? {
        return routeService.create(uiRoute)
    }

    @GET
    @Produces("application/json")
    fun find(): List<UIRoute> {
        return routeService.findAllRoutes()
    }

    @DELETE
    @Produces("application/json")
    @Path("/{id}")
    fun delete(@PathParam("id") routeName: String): UIRoute? {
        return routeService.delete(routeName)
    }

    @PUT
    @Consumes("application/json")
    @Path("/{id}")
    fun update(uiRoute: UIRoute) {
        return routeService.update(uiRoute)
    }

    @DELETE
    @Produces("application/json")
    @Path("/deleteAll")
    fun deleteAll(): String {
        return routeService.deleteAll()
    }
}
