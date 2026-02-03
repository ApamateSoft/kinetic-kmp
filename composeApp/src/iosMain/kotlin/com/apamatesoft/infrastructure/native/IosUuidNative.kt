package com.apamatesoft.infrastructure.native

import platform.Foundation.NSUUID

class IosUuidNative : UuidNative {
    override fun generate(): String {
        return NSUUID().UUIDString()
    }
}
