package com.orange.camara.router.admin.api

import jakarta.validation.Valid
import jakarta.ws.rs.Consumes
import jakarta.ws.rs.DELETE
import jakarta.ws.rs.GET
import jakarta.ws.rs.POST
import jakarta.ws.rs.PUT
import jakarta.ws.rs.Path
import jakarta.ws.rs.PathParam
import jakarta.ws.rs.Produces

@Path("/admin/apis")
class ApiController(private val apiService: ApiService) {
    @POST
    @Produces("application/json")
    @Consumes("application/json")
    fun create(@Valid uiApi: UIApi): UIApi? {
        return apiService.createApi(uiApi)
    }

    @PUT
    @Path("/{name}")
    @Consumes("application/json")
    fun update(@Valid uiApi: UIApi) {
        return apiService.updateApi(uiApi)
    }

    @GET
    @Produces("application/json")
    @Consumes("application/json")
    fun find(): List<UIApi> {
        return apiService.findAll()
    }

    @DELETE
    @Produces("application/json")
    @Path("/{id}")
    fun delete(@PathParam("id") apiName: String) {
        return apiService.deleteApiByName(apiName)
    }
}
