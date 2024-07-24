import { RequestResponse } from "../app/model/RequestResponse"

class UserService {
    private baseUrl: string = 'http://localhost:8080'
    private path: string = '/api/users'

    async getCurrentUser(): Promise<any> {
        var specificPath: string = '/me'

        const token = localStorage.getItem('token');

        const response = await fetch(`${this.baseUrl}${this.path}${specificPath}`, {
            method: 'GET',
            headers: {
                'Content-Type': 'application/json',
                Authorization: `Bearer ${token}`
            }
        })

        if (!response.ok) {
            throw new Error('Network response was not ok')
        }

        var data = await response.json()

        return new RequestResponse(response.status, data)
    }

    async pruebacsrf(): Promise<any> {
        var specificPath: string = '/prueba'

        const token = localStorage.getItem('token');

        const response = await fetch(`${this.baseUrl}${this.path}${specificPath}`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                Authorization: `Bearer ${token}`
            }
        })

        if (!response.ok) {
            throw new Error('Network response was not ok')
        }

        var data = await response.json()

        return new RequestResponse(response.status, data)
    }
}

export default UserService
