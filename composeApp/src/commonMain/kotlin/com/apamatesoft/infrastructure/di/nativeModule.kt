package com.apamatesoft.infrastructure.di

import org.koin.dsl.module

/**
 * Koin module for platform-specific (native) implementations.
 * 
 * This module should be provided by each platform (Android, iOS)
 * with their specific implementations.
 * 
 * Example implementations:
 * - PermissionsController (Moko Permissions)
 * - Platform-specific services
 * - Native APIs
 */
expect val nativeModule: org.koin.core.module.Module
