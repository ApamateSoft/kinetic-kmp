package com.apamatesoft.kinetic.contract.emitter

import com.apamatesoft.kinetic.core.entity.CheckPoint

/**
 * Emitter interface for CheckPoint data.
 * 
 * This interface defines the contract for emitting checkpoint data periodically,
 * such as location updates during a tracking session.
 */
interface CheckPointEmitter : Emitter<CheckPoint>
