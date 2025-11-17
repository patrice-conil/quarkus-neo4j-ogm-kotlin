package com.pconil.neo4j

import org.neo4j.ogm.annotation.Id
import org.neo4j.ogm.annotation.NodeEntity
import org.neo4j.ogm.annotation.Property
import org.neo4j.ogm.annotation.Relationship

@NodeEntity
class Route {
    @Id
    @Property(name = "path")
    var path: String = "/"

    @Relationship(type =  "HAS_ROUTE", direction = Relationship.Direction.INCOMING)
    lateinit var api: Api
}
