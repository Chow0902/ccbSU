package com.ccbsu.manager.data.repository

import com.ccbsu.manager.data.model.Module
import com.ccbsu.manager.data.model.ModuleUpdateInfo

interface ModuleRepository {
    suspend fun getModules(): Result<List<Module>>
    suspend fun checkUpdate(module: Module): Result<ModuleUpdateInfo>
}
