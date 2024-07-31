import { useEffect } from 'react'
import { useNavigate, useParams } from 'react-router-dom'
import UserService from '../../services/UserService'

const ActivateUserPage = () => {
    const navigate = useNavigate()
    const { token } = useParams<{ token: string }>()

    useEffect(() => {
        const activateUser = async () => {
            try {
                const response = await new UserService().activateUser(token)

                if (response.status === 200) {
                    navigate('/login')
                } else {
                    console.error('Error activating user:', response.status)
                }
            } catch (error) {
                console.error('Error activating user:', error)
            }
        }

        if (token) {
            activateUser()
        } else {
            console.error('No token provided')
        }
    }, [navigate, token])

    return <div>Activating user...</div>
}

export default ActivateUserPage