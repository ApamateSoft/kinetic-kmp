package com.apamatesoft.infrastructure.imp.repository.route

import com.apamatesoft.infrastructure.mapper.toCheckPoint
import com.apamatesoft.infrastructure.mapper.toRoute
import com.apamatesoft.kinetic.db.CheckPointsQueries
import com.apamatesoft.kinetic.db.RoutesQueries
import com.apamatesoft.kinetic.contract.repository.route.RouteLocalSource
import com.apamatesoft.kinetic.core.entity.Route

/**
 * Implementation of RouteLocalSource using SQLDelight.
 * 
 * @property routesQueries SQLDelight queries for route operations
 * @property checkPointsQueries SQLDelight queries for checkpoint operations
 */
class RouteLocalSourceImp(
    private val routesQueries: RoutesQueries,
    private val checkPointsQueries: CheckPointsQueries
) : RouteLocalSource {
    
    private var cachedRoute: Route? = null
    
    override suspend fun save(data: Route) {
        routesQueries.insert(
            id = data.id,
            distance = data.distance,
            duration = data.duration,
            avgSpeed = data.avgSpeed,
            maxSpeed = data.maxSpeed,
            elevationGain = data.elevationGain,
            elevationLoss = data.elevationLoss,
            movingTime = data.movingTime,
            minAltitude = data.minAltitude,
            maxAltitude = data.maxAltitude,
            createdAt = if (data.createdAt == 0L) kotlinx.datetime.Clock.System.now().toEpochMilliseconds() else data.createdAt
        )
        cachedRoute = data
    }

    override suspend fun update(data: Route) {
        routesQueries.update(
            distance = data.distance,
            duration = data.duration,
            avgSpeed = data.avgSpeed,
            maxSpeed = data.maxSpeed,
            elevationGain = data.elevationGain,
            elevationLoss = data.elevationLoss,
            movingTime = data.movingTime,
            minAltitude = data.minAltitude,
            maxAltitude = data.maxAltitude,
            id = data.id
        )
        cachedRoute = data
    }
    
    override suspend fun load(): Route? {
        return cachedRoute
    }
    
    override suspend fun clear() {
        routesQueries.deleteAll()
        cachedRoute = null
    }
    
    override suspend fun getById(id: String): Route? {
        val routeRecord = routesQueries.selectById(id).executeAsOneOrNull() ?: return null
        val checkPointRecords = checkPointsQueries.selectByRouteId(id).executeAsList()
        val checkPoints = checkPointRecords.map { it.toCheckPoint() }
        return routeRecord.toRoute(checkPoints)
    }
    
    override suspend fun getAll(): List<Route> {
        val routeRecords = routesQueries.selectAll().executeAsList()
        return routeRecords.map { routeRecord ->
            val checkPointRecords = checkPointsQueries.selectByRouteId(routeRecord.id).executeAsList()
            val checkPoints = checkPointRecords.map { it.toCheckPoint() }
            routeRecord.toRoute(checkPoints)
        }
    }
    
    override suspend fun deleteById(id: String) {
        routesQueries.deleteById(id)
        if (cachedRoute?.id == id) {
            cachedRoute = null
        }
    }
}
