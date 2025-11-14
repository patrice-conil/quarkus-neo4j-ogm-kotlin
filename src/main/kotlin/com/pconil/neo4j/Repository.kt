package com.orange.camara.router.admin.sandbox

import com.orange.camara.router.configuration.Constant.DEPTH
import jakarta.enterprise.context.RequestScoped
import org.neo4j.ogm.session.Session
import org.neo4j.ogm.session.SessionFactory

@RequestScoped
class SandboxRepository(
    @Suppress("CdiInjectionPointsInspection") sessionFactory: SessionFactory,
) : ISandboxRepository {

    private val session: Session = sessionFactory.openSession()

    override fun findSandboxByName(name: String): Sandbox? {
        return session.load(Sandbox::class.java, name, DEPTH)
    }

    override fun createSandbox(sandbox: Sandbox): Sandbox {
        session.save(sandbox)
        return sandbox
    }

    override fun deleteSandbox(name: String): Sandbox {
        val sandbox = session.load(Sandbox::class.java, name, DEPTH)
        requireNotNull(sandbox) { "No sandbox found for $name" }

        val req = "MATCH (r:PhoneRange)<-[hr: HAS_RANGE]-(s:Sandbox {name:'$name'})" +
            "<-[h: HAS_API]-(a:Api) DETACH DELETE s"
        session.query(Sandbox::class.java, req, emptyMap<String, Any?>())
        return sandbox
    }

    override fun findAllSandboxes(): List<Sandbox> {
        val query = "MATCH (s:Sandbox) <- [r:HAS_API] - (a:Api) RETURN s,r,a"
        val sandboxes = session.query(Sandbox::class.java, query,emptyMap<String, String>())
        return sandboxes.toList()
    }

    override fun findSandboxesByServiceName(serviceName: String): List<Sandbox> {
        val query = "MATCH (s:Sandbox) <-[r:HAS_API]-(se:Api {name:'$serviceName'}) return s,r,se"
        return session.query(Sandbox::class.java, query, emptyMap<String, String>()).toList()
    }

    override fun findSandboxesByPhoneNumber(phoneNumber: String): List<Sandbox> {
        val query = "MATCH (s:Sandbox) - [h:HAS_RANGE] -> (p: PhoneRange) WHERE p.begin <= '$phoneNumber' " +
            "AND p.end >= '$phoneNumber' RETURN s,h,p"
        return session.query(Sandbox::class.java, query, emptyMap<String, String>()).toList()
    }

    override fun updateSandbox(sandbox: Sandbox) {
        session.save(sandbox)
    }

    override fun deleteAll(): String {
        val query = "MATCH (n) DETACH DELETE n"
        session.query(query, emptyMap<String, Any?>())
        return "Clear done"
    }
}
