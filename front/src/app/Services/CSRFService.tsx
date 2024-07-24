class CSRFService {
    private baseUrl: string = 'http://localhost:8080'
    private path: string = '/api/csrf'

    async getCSRFToken(): Promise<any> {
        const token = localStorage.getItem('token');

        const response = await fetch(`${this.baseUrl}${this.path}`, {
            method: 'GET',
            headers: {
            'Content-Type': 'application/json',
            'Authorization': `Bearer ${token}`
            }
        })

        if (!response.ok) {
            throw new Error('Network response was not ok')
        }

        var data = await response.json()

        if(response.status === 200)
            return data.token
        else
            return null
    }
}

export default CSRFService
