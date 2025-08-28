import axios from 'axios'

export const api = axios.create({
  baseURL: '/api', // proxied to backend in vite.config.js
  timeout: 10000
})