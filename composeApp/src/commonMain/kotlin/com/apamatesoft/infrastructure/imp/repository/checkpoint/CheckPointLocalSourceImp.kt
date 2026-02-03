package com.apamatesoft.infrastructure.imp.repository.checkpoint

import com.apamatesoft.infrastructure.mapper.toCheckPoint
import com.apamatesoft.kinetic.db.CheckPointsQueries
import com.apamatesoft.kinetic.contract.repository.checkpoint.CheckPointLocalSource
import com.apamatesoft.kinetic.core.entity.CheckPoint

/**
 * Implementation of CheckPointLocalSource using SQLDelight.
 * 
 * @property checkPointsQueries SQLDelight queries for checkpoint operations
 */
class CheckPointLocalSourceImp(
    private val checkPointsQueries: CheckPointsQueries
) : CheckPointLocalSource {
    
    private var data: CheckPoint? = null
    private var listeners: Set<suspend (CheckPoint?) -> Unit> = emptySet()
    
    override suspend fun save(data: CheckPoint) {
        this.data = data
        // Iterate over a copy to prevent ConcurrentModificationException
        listeners.toList().forEach { listener ->
            listener(data)
        }
    }
    
    override suspend fun load(): CheckPoint? {
        return data
    }
    
    override suspend fun clear() {
        checkPointsQueries.deleteAll()
        data = null
    }
    
    override suspend fun create(routeId: String, checkPoint: CheckPoint) {
        checkPointsQueries.insert(
            routeId = routeId,
            latitude = checkPoint.coordinate.lat,
            longitude = checkPoint.coordinate.lng,
            altitude = checkPoint.coordinate.altitude,
            speed = checkPoint.speed,
            distance = checkPoint.distance,
            avgSpeed = checkPoint.avgSpeed,
            unixTime = checkPoint.unixTime
        )
        save(checkPoint)
    }
    
    override suspend fun getByRoute(routeId: String): List<CheckPoint> {
        val checkPointRecords = checkPointsQueries.selectByRouteId(routeId).executeAsList()
        return checkPointRecords.map { it.toCheckPoint() }
    }
    
    override suspend fun add(listener: suspend (CheckPoint?) -> Unit) {
        listeners = listeners + listener
        // Execute callback with current data value
        listener(data)
    }
    
    override fun remove(listener: suspend (CheckPoint?) -> Unit) {
        listeners = listeners - listener
    }
    
    override fun removeAll() {
        listeners = emptySet()
    }
    
    override suspend fun deleteByRoute(routeId: String) {
        checkPointsQueries.deleteByRouteId(routeId)
    }
}
