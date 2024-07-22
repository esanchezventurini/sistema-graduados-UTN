import { RequestResponse } from "../model/RequestResponse"
import { UserLogin } from "../model/UserLogin"

class AuthService {
    private baseUrl: string = 'http://localhost:8080'
    private path: string = '/api/auth'

    async registerUser(code: any): Promise<any> {
        const response = await fetch(`${this.baseUrl}${this.path}`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: code,
        })

        if (!response.ok) {
            throw new Error('Network response was not ok')
        }

        var data = await response.json()

        return new RequestResponse(response.status, data)
    }

    async login(userLogin: UserLogin): Promise<any> {
        var specificPath: string = '/login'

        const response = await fetch(`${this.baseUrl}${this.path}${specificPath}`, {
            method: 'POST',
            headers: {
            'Content-Type': 'application/json',
            },
            body: JSON.stringify(userLogin),
        })

        if (!response.ok) {
            throw new Error('Network response was not ok')
        }

        var data = await response.json()

        return new RequestResponse(response.status, data)
    }
}

export default AuthService
