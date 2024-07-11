class UserService {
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

        return response.json()
    }
}

export default UserService
