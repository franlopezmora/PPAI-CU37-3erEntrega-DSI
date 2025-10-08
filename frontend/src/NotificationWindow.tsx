import React from 'react'

interface NotificationData {
  numeroOrden: number
  estacion: string
  sismografo: string
  estado: string
  fechaHora: string
  motivos: Array<{ descripcion: string; comentario: string }>
  empleado: { nombre: string; apellido: string; mail: string }
}

interface NotificationWindowProps {
  type: 'mail' | 'ccrs'
  data: NotificationData
  isOpen: boolean
  onClose: () => void
}

export default function NotificationWindow({ type, data, isOpen, onClose }: NotificationWindowProps) {
  if (!isOpen) return null

  const isMail = type === 'mail'
  const title = isMail ? 'Notificación por Email' : 'Pantalla CCRS'
  const icon = isMail ? (
    <svg className="h-6 w-6 text-blue-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
      <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M3 8l7.89 4.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z" />
    </svg>
  ) : (
    <svg className="h-6 w-6 text-green-500" fill="none" stroke="currentColor" viewBox="0 0 24 24">
      <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M9.75 17L9 20l-1 1h8l-1-1-.75-3M3 13h18M5 17h14a2 2 0 002-2V5a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z" />
    </svg>
  )

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center bg-black bg-opacity-50">
      <div className="mx-4 w-full max-w-md rounded-lg bg-white shadow-xl dark:bg-gray-800">
        <div className="flex items-center justify-between border-b border-gray-200 p-4 dark:border-gray-700">
          <div className="flex items-center space-x-3">
            {icon}
            <h3 className="text-lg font-semibold text-gray-900 dark:text-white">{title}</h3>
          </div>
          <button
            onClick={onClose}
            className="rounded-lg p-1 text-gray-400 hover:bg-gray-100 hover:text-gray-600 dark:hover:bg-gray-700 dark:hover:text-gray-300"
          >
            <svg className="h-5 w-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M6 18L18 6M6 6l12 12" />
            </svg>
          </button>
        </div>

        <div className="p-4">
          {isMail ? (
            <div className="space-y-4">
              <div className="rounded-lg bg-blue-50 p-3 dark:bg-blue-900/20">
                <p className="text-sm font-medium text-blue-900 dark:text-blue-100">Email enviado a:</p>
                <p className="text-sm text-blue-700 dark:text-blue-300">{data.empleado.mail}</p>
              </div>
              
              <div>
                <h4 className="mb-2 text-sm font-medium text-gray-700 dark:text-gray-300">Asunto:</h4>
                <p className="text-sm text-gray-900 dark:text-white">
                  Orden de Inspección #{data.numeroOrden} - Cerrada
                </p>
              </div>

              <div>
                <h4 className="mb-2 text-sm font-medium text-gray-700 dark:text-gray-300">Mensaje:</h4>
                <div className="rounded-lg bg-gray-50 p-3 dark:bg-gray-700">
                  <p className="text-sm text-gray-900 dark:text-white">
                    La orden de inspección #{data.numeroOrden} ha sido cerrada exitosamente.
                  </p>
                </div>
              </div>
            </div>
          ) : (
            <div className="space-y-4">
              <div className="rounded-lg bg-green-50 p-3 dark:bg-green-900/20">
                <p className="text-sm font-medium text-green-900 dark:text-green-100">Sistema:</p>
                <p className="text-sm text-green-700 dark:text-green-300">Centro de Control de Red Sismológica</p>
              </div>
            </div>
          )}

          <div className="mt-4 space-y-3">
            <div className="grid grid-cols-2 gap-4">
              <div>
                <p className="text-xs font-medium text-gray-500 dark:text-gray-400">Orden:</p>
                <p className="text-sm font-medium text-gray-900 dark:text-white">#{data.numeroOrden}</p>
              </div>
              <div>
                <p className="text-xs font-medium text-gray-500 dark:text-gray-400">Estación:</p>
                <p className="text-sm font-medium text-gray-900 dark:text-white">{data.estacion}</p>
              </div>
            </div>

            <div className="grid grid-cols-2 gap-4">
              <div>
                <p className="text-xs font-medium text-gray-500 dark:text-gray-400">Sismógrafo:</p>
                <p className="text-sm font-medium text-gray-900 dark:text-white">{data.sismografo}</p>
              </div>
              <div>
                <p className="text-xs font-medium text-gray-500 dark:text-gray-400">Estado:</p>
                <p className="text-sm font-medium text-red-600 dark:text-red-400">{data.estado}</p>
              </div>
            </div>

            <div>
              <p className="text-xs font-medium text-gray-500 dark:text-gray-400">Fecha y hora:</p>
              <p className="text-sm font-medium text-gray-900 dark:text-white">{data.fechaHora}</p>
            </div>

            {!isMail && (
              <div>
                <p className="text-xs font-medium text-gray-500 dark:text-gray-400">Responsable:</p>
                <p className="text-sm font-medium text-gray-900 dark:text-white">
                  {data.empleado.nombre} {data.empleado.apellido}
                </p>
              </div>
            )}
          </div>

          <div className="mt-4">
            <p className="mb-2 text-sm font-medium text-gray-700 dark:text-gray-300">Motivos:</p>
            <div className="space-y-2">
              {data.motivos.map((motivo, index) => (
                <div key={index} className="rounded-lg bg-gray-50 p-3 dark:bg-gray-700">
                  <p className="text-sm font-medium text-gray-900 dark:text-white">{motivo.descripcion}</p>
                  <p className="text-xs text-gray-600 dark:text-gray-400">{motivo.comentario}</p>
                </div>
              ))}
            </div>
          </div>
        </div>

        <div className="border-t border-gray-200 p-4 dark:border-gray-700">
          <button
            onClick={onClose}
            className="w-full rounded-lg bg-emerald-600 px-4 py-2 text-sm font-medium text-white hover:bg-emerald-700 focus:outline-none focus:ring-2 focus:ring-emerald-500 focus:ring-offset-2"
          >
            Cerrar
          </button>
        </div>
      </div>
    </div>
  )
}
