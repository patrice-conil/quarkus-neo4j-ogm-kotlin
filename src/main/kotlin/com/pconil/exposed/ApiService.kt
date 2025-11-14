package com.pconil.exposed

import com.pconil.neo4j.Api
import com.pconil.neo4j.Repository
import jakarta.enterprise.context.ApplicationScoped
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

    private fun toUpdateApi(uiApi: UIApi): Api {
        val api = repository.findApiByName(uiApi.name) ?: Api().apply { name =uiApi.name }

        api.sandboxes.clear()
        api.sandboxes.addAll(
            uiApi.sandboxNames
                .map { repository.findSandboxByName(it)!! }
        )
        return api
    }
}
