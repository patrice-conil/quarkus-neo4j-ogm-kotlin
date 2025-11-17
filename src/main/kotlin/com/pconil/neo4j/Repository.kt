package com.pconil.neo4j

import jakarta.enterprise.context.RequestScoped
import org.neo4j.ogm.session.Session
import org.neo4j.ogm.session.SessionFactory

@RequestScoped
class Repository(
    @Suppress("CdiInjectionPointsInspection") sessionFactory: SessionFactory,
) {
    companion object{
        const val DEPTH = 2
    }
    
    private val session: Session = sessionFactory.openSession()

    fun findSandboxByName(name: String): Sandbox? {
        return session.load(Sandbox::class.java, name)
    }

    fun createSandbox(sandbox: Sandbox): Sandbox {
        session.save(sandbox)
        return sandbox
    }

    fun deleteSandbox(name: String): Sandbox {
        val sandbox = session.load(Sandbox::class.java, name, DEPTH)
        requireNotNull(sandbox) { "No sandbox found for $name" }

        val req = "MATCH (s:Sandbox {name:'$name'}) OPTIONAL MATCH (s) - [h: HAS_API] ->(a:Api) DETACH DELETE s"
        session.query(Sandbox::class.java, req, emptyMap<String, Any?>())
        return sandbox
    }

    fun findAllSandboxes(): List<Sandbox> {
        val query = "MATCH (s:Sandbox) OPTIONAL MATCH (s) - [r:HAS_API] -> (a:Api) RETURN s,r,a"
        val sandboxes = session.query(Sandbox::class.java, query,emptyMap<String, String>())
        return sandboxes.toList()
    }

    fun updateSandbox(sandbox: Sandbox) {
        session.save(sandbox)
    }

    fun findApiByName(name: String): Api? {
        return session.load(Api::class.java, name)
    }

    fun deleteApiByName(name: String) {
        val api = session.load(Api::class.java, name)
        requireNotNull(api) { "No api found for $name" }
        session.delete(api)
    }

    fun createApi(api: Api): Api {
        session.save(api)
        return api  //session.load(Api::class.java, api.name)
    }

    fun updateApi(api: Api) {
        session.save(api)
    }

    fun findAllApis(): List<Api> {
        return session.loadAll(Api::class.java).toList()
    }

    fun deleteAll(): String {
        val query = "MATCH (n) DETACH DELETE n"
        session.query(query, emptyMap<String, Any?>())
        return "Clear done"
    }

    fun createRoute(route: Route): Route {
        session.save(route)
        return route
    }

    fun updateRoute(route: Route): Route {
        session.save(route)
        return route
    }

    fun findAllRoutes(): List<Route> {
        return session.loadAll(Route::class.java).toList()
    }

    fun deleteRoute(path: String): Route {
        val route = session.load(Route::class.java, path)
        requireNotNull(route) { "No route found for $path" }
        session.delete(route)
        return route
    }

    fun findRouteByPath(path: String): Route? {
        return session.load(Route::class.java, path)
    }

}
