package com.sportmate.desktop.domain.repository

import com.sportmate.desktop.domain.model.AuthSessionBo

internal interface SessionStorage {
    suspend fun read(): AuthSessionBo?
    suspend fun write(session: AuthSessionBo)
    suspend fun clear()
}
