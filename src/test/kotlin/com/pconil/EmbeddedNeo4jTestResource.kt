package com.pconil

import io.quarkus.test.common.QuarkusTestResourceLifecycleManager
import org.neo4j.harness.Neo4j
import org.neo4j.harness.Neo4jBuilders

class EmbeddedNeo4jTestResource : QuarkusTestResourceLifecycleManager {
    private lateinit var fixture: String
    private lateinit var embeddedDatabaseServer: Neo4j

    override fun init(initArgs: Map<String, String>) {
        this.fixture = initArgs.getOrDefault("fixture", "")
    }

    override fun start(): Map<String, String> {
        this.embeddedDatabaseServer = Neo4jBuilders.newInProcessBuilder()
            .withDisabledServer()
            .withFixture(fixture)
            .build()

        val uri = this.embeddedDatabaseServer.boltURI().toString()

        return mapOf(
            "quarkus.neo4j.uri" to uri,
            "quarkus.neo4j.authentication.username" to "neo4j",
            "quarkus.neo4j.authentication.password" to "n/a"
        )
    }

    override fun stop() {
        this.embeddedDatabaseServer.close()
    }
}
