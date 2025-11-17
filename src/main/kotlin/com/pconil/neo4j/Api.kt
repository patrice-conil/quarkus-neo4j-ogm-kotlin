package com.pconil.neo4j

import org.neo4j.ogm.annotation.Id
import org.neo4j.ogm.annotation.NodeEntity
import org.neo4j.ogm.annotation.Property
import org.neo4j.ogm.annotation.Relationship

@NodeEntity(label = "Api")
class Api {
    @Id
    @Property(name = "name")
    var name: String = "name"

    @Suppress("unused")
    @Relationship(type = "HAS_API", direction = Relationship.Direction.INCOMING)
    val sandboxes: MutableList<Sandbox> = mutableListOf()

    @Suppress("unused")
    @Relationship(type = "HAS_ROUTE", direction = Relationship.Direction.OUTGOING)
    val routes: MutableList<Route> = mutableListOf()
}
