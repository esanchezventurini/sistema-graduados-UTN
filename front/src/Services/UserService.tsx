import { ApiRoutes } from '../helpers/routes'
import fetchApi from './fetchApi'

const baseUrl = `${process.env.REACT_APP_API_URL}/api/users`

export const getCurrentUser = async () => {
    return fetchApi(`${baseUrl}${ApiRoutes.users.me}`, {
        method: 'GET',
    })
}

export const pruebaCSRF = async () => {
    return fetchApi(`${baseUrl}/prueba`, {
        method: 'POST',
    })
}
