package com.pconil.exposed

import com.pconil.neo4j.Api
import com.pconil.neo4j.Repository
import jakarta.enterprise.context.ApplicationScoped
import jdk.internal.org.jline.utils.Colors.s
import java.util.logging.Logger

@ApplicationScoped
class ApiService(
    private val repository: Repository,
) {
    private val logger: Logger = Logger.getLogger(this.javaClass.canonicalName)

    fun createApi(uiApi: UIApi): UIApi? {
        return toUIApi(repository.createApi(toApi(uiApi)))
    }

    fun updateApi(uiApi: UIApi) {
        return repository.updateApi(toUpdateApi(uiApi))
    }

    fun deleteApiByName(name: String) {
        repository.deleteApiByName(name)
    }

    fun findAll(): List<UIApi> {
        return repository.findAllApis().map { toUIApi(it)!! }
    }

    fun toUIApi(api: Api?): UIApi? {
        return api?.let { UIApi(api.name, api.sandboxes.map { it.name }) }
    }

    private fun toApi(apiData: UIApi): Api {
        val s = apiData.sandboxNames.mapNotNull { repository.findSandboxByName(it) }

        return (repository.findApiByName(apiData.name) ?: Api()).apply {
            name = apiData.name
            sandboxes.clear()
            sandboxes.addAll(s)
            logger.fine("update sandboxes ${sandboxes.map { it.name }}")
        }
    }

    private fun toUpdateApi(apiData: UIApi): Api {
        val s = apiData.sandboxNames.mapNotNull { repository.findSandboxByName(it) }
        return repository.findApiByName(apiData.name)?.apply {
            name = apiData.name
            sandboxes.clear()
            sandboxes.addAll(s)
            logger.fine("update sandboxes ${sandboxes.map { it.name }}")
        } ?: throw  NoSuchElementException("Api with name ${apiData.name} not found")
    }
}
