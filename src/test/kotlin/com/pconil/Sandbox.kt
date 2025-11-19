package com.pconil

import org.neo4j.ogm.annotation.Id
import org.neo4j.ogm.annotation.NodeEntity
import org.neo4j.ogm.annotation.Property
import org.neo4j.ogm.annotation.Relationship

@NodeEntity(label = "Sandbox")
class Sandbox {
    @Id
    @Property(name = "name")
    var name: String = "name"

    @Relationship(type =  "EXPOSES_API", direction = Relationship.Direction.OUTGOING)
    val apis: MutableList<Api> = mutableListOf()
}
