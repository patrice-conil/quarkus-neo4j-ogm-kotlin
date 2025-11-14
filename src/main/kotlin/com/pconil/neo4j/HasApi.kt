package com.pconil.neo4j

import org.neo4j.ogm.annotation.EndNode
import org.neo4j.ogm.annotation.GeneratedValue
import org.neo4j.ogm.annotation.Id
import org.neo4j.ogm.annotation.RelationshipEntity
import org.neo4j.ogm.annotation.StartNode

@RelationshipEntity(type = "HAS_API")
@Suppress("unused")
class HasApi {
    @Id
    @GeneratedValue
    var id: Long? = null

    @StartNode
    lateinit var sandbox: Sandbox

    @EndNode
    lateinit var api: Api
}
