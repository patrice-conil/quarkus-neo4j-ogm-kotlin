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
@Path("/admin/sandboxes")
class SandboxController(val sandboxService: SandboxService) {

    @POST
    @Consumes("application/json")
    @Produces("application/json")
    fun create(uiSandbox: UISandbox): UISandbox? {
        return sandboxService.create(uiSandbox)
    }

    @GET
    @Produces("application/json")
    fun find(): List<UISandbox> {
        return sandboxService.findAllSandboxes()
    }

    @DELETE
    @Produces("application/json")
    @Path("/{id}")
    fun delete(@PathParam("id") sandboxName: String): UISandbox? {
        return sandboxService.delete(sandboxName)
    }

    @PUT
    @Consumes("application/json")
    @Path("/{id}")
    fun update(uiSandbox: UISandbox) {
        return sandboxService.update(uiSandbox)
    }

    @DELETE
    @Produces("application/json")
    @Path("/deleteAll")
    fun deleteAll(): String {
        return sandboxService.deleteAll()
    }
}
