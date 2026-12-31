package com.ccbsu.manager.data.repository

import com.ccbsu.manager.data.model.AppInfo
import com.ccbsu.manager.data.model.AppList

interface SuperUserRepository {
    suspend fun getAppList(force: Boolean = false): Result<AppList>
    suspend fun refreshProfiles(currentApps: List<AppInfo>): Result<List<AppInfo>>
}
