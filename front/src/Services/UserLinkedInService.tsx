import { RequestResponse } from "../app/model/RequestResponse"

class UserLinkedInService {
    private baseUrl: string = 'http://localhost:8080'
    private path: string = '/api/linkedInUsers'

    async linkedInUsers(code: string): Promise<any> {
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
}

export default UserLinkedInService
