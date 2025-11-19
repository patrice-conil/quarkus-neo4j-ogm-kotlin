package com.pconil

import jakarta.enterprise.context.ApplicationScoped
import org.neo4j.ogm.session.SessionFactory

@ApplicationScoped
@Suppress("CdiInjectionPointsInspection")
class NeoSession (val sessionFactory: SessionFactory)
