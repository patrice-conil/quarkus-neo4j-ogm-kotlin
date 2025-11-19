package com.pconil

import com.pconil.neo4j.Api
import com.pconil.neo4j.Sandbox
import io.quarkus.test.common.QuarkusTestResource
import io.quarkus.test.junit.QuarkusTest
import jakarta.inject.Inject
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestInstance

@QuarkusTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@QuarkusTestResource(EmbeddedNeo4jTestResource::class, restrictToAnnotatedClass = true)
class NeoTest {
    @Inject
    lateinit var neoSession: NeoSession

    @Test
    fun checkConsistency() {
        val session = neoSession.sessionFactory.openSession()

        session.clear()

        val s1 = createSandbox("s1")
        val s2 = createSandbox("s2")
        val s3 = createSandbox("s3")
        val a1 = createApi("a1", listOf(s1, s2))
        val a2 = createApi("a2", listOf(s1, s2))

        session.save(listOf(a1, a2))

        var sandboxes = session.loadAll(Sandbox::class.java, 2)
        assertThat(sandboxes.count()).isEqualTo(2)

        var apis = session.loadAll(Api::class.java, 2)
        assertThat(apis.size).isEqualTo(2)
        assertThat(apis.fold(emptySet<Sandbox>()) { acc, a -> acc + a.sandboxes }.size).isEqualTo(2)

        a2.sandboxes.clear()
        a2.sandboxes.addAll(listOf(s1, s3))

        // Here saving without depth introduce inconsistency
        session.save(a2)

        sandboxes = session.loadAll(Sandbox::class.java, 2)
        apis = session.loadAll(Api::class.java, 2)

        assertThat(sandboxes.count()).isEqualTo(3)
        // The removed sandbox still remain
        assertThat(apis.first { it.name == "a2" }?.sandboxes?.size).isEqualTo(3)

        a2.sandboxes.clear()
        a2.sandboxes.addAll(listOf(s1, s3))

        // Here saving with depth to remove inconsistency
        session.save(a2, 2)
        assertThat(apis.first { it.name == "a2" }?.sandboxes?.size).isEqualTo(2)
    }

    fun createApi(name: String, sandboxList: List<Sandbox>) = Api().apply {
        this.name = name
        sandboxes += sandboxList
    }

    fun createSandbox(name: String) = Sandbox().apply {
        this.name = name
        entrypoint = "http://localhost:8080"
    }
}
