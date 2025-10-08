import React from 'react'
import Login from './Login'
import NotificationWindow from './NotificationWindow'

type Orden = { numeroOrden: string; estacion: string; idSismografo: string; fechaFinalizacion: string }
type MotivoTipo = { idTipo: number; descripcion: string }

export default function App() {
  const [token, setToken] = React.useState<string | null>(null)
  const [cargando, setCargando] = React.useState(true)
  const [ordenes, setOrdenes] = React.useState<Orden[]>([])
  const [motivos, setMotivos] = React.useState<MotivoTipo[]>([])
  const [seleccion, setSeleccion] = React.useState<string>('')
  const [observacion, setObservacion] = React.useState('')
  const [motivoId, setMotivoId] = React.useState<number | ''>('')
  const [motivoComentario, setMotivoComentario] = React.useState('')
  const [motivosElegidos, setMotivosElegidos] = React.useState<{ idTipo: number; comentario: string }[]>([])
  const [resultado, setResultado] = React.useState<string>('')
  const [notificarMail, setNotificarMail] = React.useState(false)
  const [notificarCCRS, setNotificarCCRS] = React.useState(false)
  const [showMailNotification, setShowMailNotification] = React.useState(false)
  const [showCCRSNotification, setShowCCRSNotification] = React.useState(false)
  const [notificationData, setNotificationData] = React.useState<any>(null)

  React.useEffect(() => {
    async function cargar() {
      try {
        const [o, m] = await Promise.all([
          fetch('/api/ordenes/eligibles', { headers: token ? { Authorization: `Bearer ${token}` } : {} }).then(r => r.json()),
          fetch('/api/motivos', { headers: token ? { Authorization: `Bearer ${token}` } : {} }).then(r => r.json())
        ])
        setOrdenes(o)
        setMotivos(m)
      } catch (e) {
        console.error(e)
      } finally {
        setCargando(false)
      }
    }
    if (token) cargar()
    else setCargando(false)
  }, [token])

  function agregarMotivo() {
    if (motivoId === '' || !motivoComentario.trim()) return
    setMotivosElegidos(prev => [...prev, { idTipo: motivoId as number, comentario: motivoComentario.trim() }])
    setMotivoId('')
    setMotivoComentario('')
  }

  async function cerrarOrden() {
    setResultado('')
    if (!seleccion) { setResultado('Seleccione una orden'); return }
    if (!observacion.trim()) { setResultado('Ingrese una observación'); return }
    if (motivosElegidos.length === 0) { setResultado('Agregue al menos un motivo'); return }
    const numero = parseInt(seleccion, 10)
    const body = { 
      observacion, 
      motivos: motivosElegidos,
      notificarMail,
      notificarCCRS
    }
    const resp = await fetch(`/api/ordenes/${numero}/cerrar`, { method: 'POST', headers: { 'Content-Type': 'application/json', ...(token ? { Authorization: `Bearer ${token}` } : {}) }, body: JSON.stringify(body) })
    const responseData = await resp.json()
    
    if (resp.ok && responseData.success) {
      setResultado('Orden cerrada con éxito')
      
      // Guardar datos de notificación y mostrar ventanas
      setNotificationData(responseData.notificacion)
      
      if (responseData.notificacion.notificarMail) {
        setShowMailNotification(true)
      }
      
      if (responseData.notificacion.notificarCCRS) {
        setShowCCRSNotification(true)
      }
      
      // refrescar listado
      const o = await fetch('/api/ordenes/eligibles', { headers: token ? { Authorization: `Bearer ${token}` } : {} }).then(r => r.json())
      setOrdenes(o)
      setSeleccion('')
      setObservacion('')
      setMotivosElegidos([])
      setNotificarMail(false)
      setNotificarCCRS(false)
    } else {
      setResultado(responseData.error || 'No se pudo cerrar la orden')
    }
  }

  if (!token) return <Login onLogged={t => setToken(t)} />

  if (cargando) return (
    <div className="min-h-dvh grid place-items-center bg-gradient-to-b from-gray-50 to-gray-100 dark:from-gray-900 dark:to-gray-950">
      <div className="text-center">
        <div className="mx-auto mb-3 h-10 w-10 animate-spin rounded-full border-2 border-gray-300 border-t-gray-900 dark:border-gray-700 dark:border-t-white" />
        <p className="text-sm text-gray-600 dark:text-gray-300">Cargando…</p>
      </div>
    </div>
  )

  return (
    <div className="min-h-dvh bg-gradient-to-b from-gray-50 to-gray-100 dark:from-gray-900 dark:to-gray-950 py-10">
      <div className="mx-auto max-w-4xl px-4">
        <header className="mb-8 flex items-center justify-between">
          <h1 className="text-2xl font-semibold tracking-tight">Cerrar Orden de Inspección</h1>
          <span className="rounded-full bg-emerald-100 px-3 py-1 text-xs font-medium text-emerald-800 dark:bg-emerald-900/30 dark:text-emerald-200">PPAI CU37</span>
        </header>

        <div className="grid gap-6">
          <section className="rounded-xl border border-gray-200 bg-white p-5 shadow-sm dark:border-gray-800 dark:bg-gray-900">
            <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">Orden elegible</label>
            <select
              value={seleccion}
              onChange={e => setSeleccion(e.target.value)}
              className="w-full rounded-lg border border-gray-300 bg-white px-3 py-2 text-sm shadow-sm outline-none transition focus:border-gray-900 focus:ring-2 focus:ring-gray-900/10 dark:border-gray-700 dark:bg-gray-950"
            >
              <option value="">— Seleccione —</option>
              {ordenes.map(o => (
                <option key={o.numeroOrden} value={o.numeroOrden}>
                  #{o.numeroOrden} — {o.estacion} — {o.idSismografo} — {o.fechaFinalizacion}
                </option>
              ))}
            </select>
          </section>

          <section className="rounded-xl border border-gray-200 bg-white p-5 shadow-sm dark:border-gray-800 dark:bg-gray-900">
            <label className="mb-2 block text-sm font-medium text-gray-700 dark:text-gray-300">Observación</label>
            <textarea
              value={observacion}
              onChange={e => setObservacion(e.target.value)}
              rows={4}
              className="w-full resize-y rounded-lg border border-gray-300 bg-white px-3 py-2 text-sm shadow-sm outline-none transition focus:border-gray-900 focus:ring-2 focus:ring-gray-900/10 dark:border-gray-700 dark:bg-gray-950"
            />
          </section>

          <section className="rounded-xl border border-gray-200 bg-white p-5 shadow-sm dark:border-gray-800 dark:bg-gray-900">
            <div className="flex flex-col gap-3 sm:flex-row sm:items-center">
              <select
                value={motivoId}
                onChange={e => setMotivoId(e.target.value ? parseInt(e.target.value, 10) as number : '')}
                className="min-w-44 rounded-lg border border-gray-300 bg-white px-3 py-2 text-sm shadow-sm outline-none transition focus:border-gray-900 focus:ring-2 focus:ring-gray-900/10 dark:border-gray-700 dark:bg-gray-950"
              >
                <option value="">— Motivo —</option>
                {motivos.map(m => (
                  <option key={m.idTipo} value={m.idTipo}>{m.descripcion}</option>
                ))}
              </select>
              <input
                placeholder="Comentario"
                value={motivoComentario}
                onChange={e => setMotivoComentario(e.target.value)}
                className="flex-1 rounded-lg border border-gray-300 bg-white px-3 py-2 text-sm shadow-sm outline-none transition focus:border-gray-900 focus:ring-2 focus:ring-gray-900/10 dark:border-gray-700 dark:bg-gray-950"
              />
              <button
                onClick={agregarMotivo}
                className="inline-flex items-center justify-center rounded-lg bg-gray-900 px-4 py-2 text-sm font-medium text-white shadow-sm transition hover:bg-black/90 active:translate-y-px dark:bg-white dark:text-gray-900"
              >
                Agregar
              </button>
            </div>
            {motivosElegidos.length > 0 && (
              <ul className="mt-4 space-y-1 text-sm text-gray-700 dark:text-gray-300">
                {motivosElegidos.map((m, i) => {
                  const mt = motivos.find(x => x.idTipo === m.idTipo)
                  return (
                    <li key={i} className="flex items-start gap-2">
                      <span className="mt-1 h-1.5 w-1.5 rounded-full bg-gray-400" />
                      <span><span className="font-medium">{mt?.descripcion}</span>: {m.comentario}</span>
                    </li>
                  )
                })}
              </ul>
            )}
          </section>

          <section className="rounded-xl border border-gray-200 bg-white p-5 shadow-sm dark:border-gray-800 dark:bg-gray-900">
            <h3 className="mb-4 text-sm font-medium text-gray-700 dark:text-gray-300">Opciones de Notificación</h3>
            <div className="space-y-3">
              <label className="flex items-center space-x-3">
                <input
                  type="checkbox"
                  checked={notificarMail}
                  onChange={e => setNotificarMail(e.target.checked)}
                  className="h-4 w-4 rounded border-gray-300 text-emerald-600 focus:ring-emerald-500"
                />
                <div className="flex items-center space-x-2">
                  <svg className="h-5 w-5 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M3 8l7.89 4.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z" />
                  </svg>
                  <span className="text-sm text-gray-700 dark:text-gray-300">Notificar por Email</span>
                </div>
              </label>
              <label className="flex items-center space-x-3">
                <input
                  type="checkbox"
                  checked={notificarCCRS}
                  onChange={e => setNotificarCCRS(e.target.checked)}
                  className="h-4 w-4 rounded border-gray-300 text-emerald-600 focus:ring-emerald-500"
                />
                <div className="flex items-center space-x-2">
                  <svg className="h-5 w-5 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M9.75 17L9 20l-1 1h8l-1-1-.75-3M3 13h18M5 17h14a2 2 0 002-2V5a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z" />
                  </svg>
                  <span className="text-sm text-gray-700 dark:text-gray-300">Notificar a Pantalla CCRS</span>
                </div>
              </label>
            </div>
            {(notificarMail || notificarCCRS) && (
              <div className="mt-3 rounded-lg bg-blue-50 p-3 dark:bg-blue-900/20">
                <p className="text-xs text-blue-700 dark:text-blue-300">
                  {notificarMail && notificarCCRS 
                    ? "Se enviarán notificaciones por email y se mostrará en la pantalla CCRS"
                    : notificarMail 
                    ? "Se enviará una notificación por email"
                    : "Se mostrará la notificación en la pantalla CCRS"
                  }
                </p>
              </div>
            )}
          </section>

          <div className="flex items-center justify-between">
            <button
              onClick={cerrarOrden}
              className="inline-flex items-center justify-center rounded-lg bg-emerald-600 px-4 py-2 text-sm font-semibold text-white shadow-sm transition hover:bg-emerald-700 active:translate-y-px"
            >
              Cerrar Orden
            </button>

            {resultado && (
              <p className="text-sm font-medium text-gray-800 dark:text-gray-200">
                {resultado}
              </p>
            )}
          </div>
        </div>
      </div>

      {/* Ventanas de Notificación */}
      {notificationData && (
        <>
          <NotificationWindow
            type="mail"
            data={notificationData}
            isOpen={showMailNotification}
            onClose={() => setShowMailNotification(false)}
          />
          <NotificationWindow
            type="ccrs"
            data={notificationData}
            isOpen={showCCRSNotification}
            onClose={() => setShowCCRSNotification(false)}
          />
        </>
      )}
    </div>
  )
}


