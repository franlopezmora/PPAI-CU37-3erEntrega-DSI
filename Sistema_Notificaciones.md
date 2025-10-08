# Sistema de Notificaciones - Cierre de Órdenes

## Flujo de Notificaciones Implementado

```mermaid
sequenceDiagram
    participant U as Usuario
    participant F as Frontend
    participant B as Backend
    participant S as Service
    participant N as Notificaciones

    U->>F: Selecciona orden y opciones de notificación
    U->>F: Cierra orden (Mail ✓, CCRS ✓)
    F->>B: POST /api/ordenes/{numero}/cerrar
    B->>S: cerrarOrden(numero, observacion, motivos, mail, ccrs)
    S->>S: Procesa cierre de orden
    S->>S: Cambia estado sismógrafo a "Fuera de Servicio"
    S->>S: Prepara datos de notificación
    S-->>B: Retorna {success: true, notificacion: {...}}
    B-->>F: Respuesta con datos de notificación
    F->>F: Abre ventana de notificación Mail
    F->>F: Abre ventana de notificación CCRS
    N-->>U: Muestra información detallada del sismógrafo
```

## Información Incluida en las Notificaciones

### Datos del Sismógrafo
- **Identificación**: ID único del sismógrafo
- **Estación**: Nombre de la estación sismológica
- **Estado**: "Fuera de Servicio"
- **Fecha y hora**: Timestamp del cambio de estado

### Motivos y Comentarios
- **Descripción del motivo**: Tipo de problema (falla de sensor, problema de alimentación, etc.)
- **Comentario detallado**: Explicación específica del problema

### Información Adicional
- **Número de orden**: Identificador de la orden cerrada
- **Responsable**: Datos del empleado que cerró la orden
- **Email**: Para notificaciones por correo electrónico

## Componentes Implementados

### Backend
- **CerrarOrdenRequest**: DTO actualizado con opciones de notificación
- **CerrarOrdenService**: Lógica de negocio para procesar notificaciones
- **CerrarOrdenController**: Endpoint que retorna información de notificación

### Frontend
- **NotificationWindow**: Componente reutilizable para mostrar notificaciones
- **App.tsx**: Lógica para manejar apertura de ventanas de notificación
- **Estados de notificación**: Control de qué ventanas mostrar

## Opciones de Notificación

1. **Solo Email**: Se abre únicamente la ventana de notificación por email
2. **Solo CCRS**: Se abre únicamente la ventana de pantalla CCRS
3. **Ambas**: Se abren ambas ventanas simultáneamente
4. **Ninguna**: No se abren ventanas de notificación

## Características de las Ventanas

- **Modal overlay**: Ventanas que aparecen sobre la interfaz principal
- **Información completa**: Todos los datos requeridos del sismógrafo y motivos
- **Diseño diferenciado**: Colores y iconos distintos para cada tipo de notificación
- **Cierre independiente**: Cada ventana se puede cerrar por separado
- **Responsive**: Adaptable a diferentes tamaños de pantalla
