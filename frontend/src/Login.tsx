import React from 'react'

type Props = { onLogged: (token: string) => void }

export default function Login({ onLogged }: Props) {
  const [username, setUsername] = React.useState('')
  const [password, setPassword] = React.useState('')
  const [error, setError] = React.useState('')

  async function submit(e: React.FormEvent) {
    e.preventDefault()
    setError('')
    try {
      const resp = await fetch('/api/login', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ username, password })
      })
      if (!resp.ok) { setError('Credenciales inválidas'); return }
      const data = await resp.json()
      const token = data.token as string
      onLogged(token)
    } catch (err) {
      setError('Error de red')
    }
  }

  return (
    <div className="min-h-dvh grid place-items-center bg-gradient-to-b from-gray-50 to-gray-100 dark:from-gray-900 dark:to-gray-950">
      <form onSubmit={submit} className="w-full max-w-sm rounded-xl border border-gray-200 bg-white p-5 shadow-sm dark:border-gray-800 dark:bg-gray-900">
        <h2 className="mb-4 text-lg font-semibold">Iniciar sesión</h2>
        <input className="mb-3 w-full rounded-lg border border-gray-300 bg-white px-3 py-2 text-sm dark:border-gray-700 dark:bg-gray-950" placeholder="Usuario" value={username} onChange={e => setUsername(e.target.value)} />
        <input className="mb-4 w-full rounded-lg border border-gray-300 bg-white px-3 py-2 text-sm dark:border-gray-700 dark:bg-gray-950" placeholder="Contraseña" type="password" value={password} onChange={e => setPassword(e.target.value)} />
        {error && <p className="mb-3 text-sm text-red-600">{error}</p>}
        <button className="w-full rounded-lg bg-gray-900 px-4 py-2 text-sm font-medium text-white dark:bg-white dark:text-gray-900">Entrar</button>
      </form>
    </div>
  )
}


