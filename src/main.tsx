import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import { App } from './ui/App'
import { commands, restorePreferences } from './ui/session'
import './ui/theme.css'

restorePreferences()
void commands().restore()
createRoot(document.getElementById('root')!).render(<StrictMode><App /></StrictMode>)
