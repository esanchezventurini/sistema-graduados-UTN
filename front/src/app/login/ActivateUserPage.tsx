import { useEffect } from 'react'
import { useNavigate, useParams } from 'react-router-dom'
import RecoverPasswordService from "../../services/RecoverPasswordService";

const ActivateUserPage = () => {
    const navigate = useNavigate()
    const { token } = useParams<{ token: string }>()
    useEffect(() => {
        if (token != null) {
            new RecoverPasswordService().activateUser(token).then((response) => {
                if (response.ok) {
                    navigate('/login')
                } else {
                    console.error('Error activating user:', response)
                }
            })
        }
    }, [navigate, token])

    return <div>Activating user...</div>
}

export default ActivateUserPage