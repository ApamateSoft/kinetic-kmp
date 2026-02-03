package com.apamatesoft.kinetic.contract.repository.route

/**
 * Repository for Route entities.
 * 
 * This repository provides access to Route local data source using delegation.
 * It exposes all methods from RouteLocalSource (LocalSource only).
 * 
 * @param local The local data source implementation
 */
class RouteRepository(
    local: RouteLocalSource
) : RouteLocalSource by local
