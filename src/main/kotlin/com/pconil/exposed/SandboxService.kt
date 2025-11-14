package com.pconil.exposed

import com.pconil.neo4j.Repository
import com.pconil.neo4j.Sandbox
import jakarta.enterprise.context.ApplicationScoped
import java.net.URI

@ApplicationScoped
class SandboxService(
    private val repository: Repository,
) {
    fun create(uiSandbox: UISandbox): UISandbox? {
        return toUISandbox(repository.createSandbox(toSandbox(uiSandbox)))
    }

   fun update(uiSandbox: UISandbox) {
        return repository.updateSandbox(toSandbox(uiSandbox))
    }

   fun delete(name: String): UISandbox? {
        return toUISandbox(repository.deleteSandbox(name))
    }

   fun findAllSandboxes(): List<UISandbox> {
        return repository.findAllSandboxes().map { toUISandbox(it)!! }
    }

   fun deleteAll(): String {
        return repository.deleteAll()
    }

    fun toUISandbox(sandbox: Sandbox?): UISandbox? {
        return sandbox?.let {
            UISandbox(
                sandbox.name,
                URI.create(sandbox.entrypoint).toURL(),
                sandbox.apis.map { it.name }
            )
        }
    }

    fun toSandbox(uiSandbox: UISandbox): Sandbox {
        val apiList = uiSandbox.apiNames.mapNotNull { repository.findApiByName(it) }
        return (repository.findSandboxByName(uiSandbox.name) ?: Sandbox()).apply {
            name = uiSandbox.name
            entrypoint = uiSandbox.entrypoint.toString()
            apis.clear()
            apis.addAll(apiList)
        }
    }
}
