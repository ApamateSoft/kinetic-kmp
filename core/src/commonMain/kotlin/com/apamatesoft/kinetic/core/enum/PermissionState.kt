package com.apamatesoft.kinetic.core.enum

/**
 * Representa los posibles estados de un permiso en un dispositivo móvil.
 */
enum class PermissionState {
    /**
     * El permiso ha sido concedido por el usuario.
     */
    GRANTED,

    /**
     * El permiso fue solicitado y denegado por el usuario, o fue revocado manualmente desde los ajustes.
     *
     * **Nota:** Este estado depende de si el Sistema Operativo tiene la capacidad de indicar que el permiso
     * fue denegado explícitamente. De lo contrario, se debe retornar [NEVER_ASKED].
     *
     * La principal diferencia con [NEVER_ASKED] es que, ante un estado [DENIED], no se debe volver a
     * solicitar el permiso directamente, sino mostrar un diálogo informativo explicando la importancia
     * del mismo para la acción deseada.
     */
    DENIED,

    /**
     * El permiso nunca ha sido solicitado al usuario.
     */
    NEVER_ASKED
}
