package com.apamatesoft.kinetic.contract.repository.checkpoint

/**
 * Repository for CheckPoint entities.
 * 
 * This repository provides access to CheckPoint local data source using delegation.
 * It exposes all methods from CheckPointLocalSource (LocalSource + Listener).
 * 
 * @param local The local data source implementation
 */
class CheckPointRepository(
    local: CheckPointLocalSource
) : CheckPointLocalSource by local
