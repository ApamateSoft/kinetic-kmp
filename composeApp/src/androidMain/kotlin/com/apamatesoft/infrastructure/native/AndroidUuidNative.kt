package com.apamatesoft.infrastructure.native

import java.util.UUID

class AndroidUuidNative : UuidNative {
    override fun generate(): String {
        return UUID.randomUUID().toString()
    }
}
