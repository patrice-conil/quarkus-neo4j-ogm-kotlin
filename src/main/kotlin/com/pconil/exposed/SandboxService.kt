package com.orange.camara.router.admin.sandbox

import com.orange.camara.router.admin.ConfigurationRepository
import jakarta.enterprise.context.ApplicationScoped
import java.net.URI

@ApplicationScoped
class SandboxService(
    private val repository: ConfigurationRepository,
) : ISandboxService {

    override fun create(uiSandbox: UISandbox): UISandbox? {
        return toUISandbox(repository.createSandbox(toSandbox(uiSandbox)))
    }

    override fun update(uiSandbox: UISandbox) {
        return repository.updateSandbox(toSandbox(uiSandbox))
    }

    override fun delete(name: String): UISandbox? {
        return toUISandbox(repository.deleteSandbox(name))
    }

    override fun findSandboxByName(name: String): UISandbox? {
        return toUISandbox(repository.findSandboxByName(name))
    }

    override fun findAllSandboxes(): List<UISandbox> {
        return repository.findAllSandboxes().map { toUISandbox(it)!! }
    }

    override fun deleteAll(): String {
        return repository.deleteAll()
    }

    fun toUISandbox(sandbox: Sandbox?): UISandbox? {
        return sandbox?.let {
            UISandbox(
                sandbox.name,
                URI.create(sandbox.entrypoint).toURL(),
                sandbox.network,
                sandbox.phoneNumberRanges.map { it.begin },
                sandbox.apis.map { it.name }
            )
        }
    }

    fun toSandbox(uiSandbox: UISandbox): Sandbox {
        val ranges = uiSandbox.phoneNumberRangeIds.mapNotNull { repository.findRangeById(it) }
        val apiList = uiSandbox.apiNames.mapNotNull { repository.findApiByName(it) }
        return (repository.findSandboxByName(uiSandbox.name) ?: Sandbox()).apply {
            name = uiSandbox.name
            entrypoint = uiSandbox.entrypoint.toString()
            network = uiSandbox.network
            phoneNumberRanges.clear()
            phoneNumberRanges.addAll(ranges)
            apis.clear()
            apis.addAll(apiList)
        }
    }
}
