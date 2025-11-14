package com.orange.camara.router.admin.api

import com.orange.camara.router.admin.ConfigurationRepository
import jakarta.enterprise.context.ApplicationScoped
import java.util.logging.Logger

@ApplicationScoped
class ApiService(
    private val repository: ConfigurationRepository,
) : IApiService {
    private val logger: Logger = Logger.getLogger(this.javaClass.canonicalName)

    override fun createApi(uiApi: UIApi): UIApi? {
        return toUIApi(repository.createApi(toApi(uiApi)))
    }

    override fun updateApi(uiApi: UIApi) {
        return repository.updateApi(toUpdateApi(uiApi))
    }

    override fun deleteApiByName(name: String) {
        repository.deleteApiByName(name)
    }

    override fun findApiByName(name: String): UIApi? {
        return toUIApi(repository.findApiByName(name))
    }

    override fun findAll(): List<UIApi> {
        return repository.findAllApis().map { toUIApi(it)!! }
    }

    fun toUIApi(api: Api?): UIApi? {
        return api?.let { UIApi(api.name, api.sandboxes.map { it.name }, api.routes.map { it.path }) }
    }

    private fun toApi(apiData: UIApi): Api {
        val s = apiData.sandboxNames.mapNotNull { repository.findSandboxByName(it) }
        val r = apiData.routePaths.mapNotNull { repository.findRouteByPath(it) }

        return (repository.findApiByName(apiData.name) ?: Api()).apply {
            name = apiData.name
            sandboxes.clear()
            sandboxes.addAll(s)
            routes.clear()
            routes.addAll(r)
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

        if (api.routes.isEmpty()) {
            api.routes.addAll(
                uiApi.routePaths.mapNotNull { repository.findRouteByPath(it) }
            )
        }

        return api
    }
}
