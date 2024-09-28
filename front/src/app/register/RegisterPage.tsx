import { useEffect, useState } from 'react'
import RegisterForm from './RegisterForm'
import UserForm from './UserForm'
import RegisterProvider from '../../context/RegisterContext'
import { useLocation } from 'react-router-dom'
import useLogout from '../../hooks/useLogout'
import useIsAuthenticated from 'react-auth-kit/hooks/useIsAuthenticated'

const RegisterPage = () => {
    const [next, setNext] = useState<boolean>(false)
    const { state } = useLocation()
    const logout = useLogout()
    const isAuthenticated = useIsAuthenticated()

    useEffect(() => {
        if (isAuthenticated) logout()
    }, [logout, isAuthenticated])

    return (
        <RegisterProvider>
            {!next ? (
                <RegisterForm
                    handleContinue={() => setNext(true)}
                    linkedInUser={state?.linkedInUser}
                />
            ) : (
                <UserForm linkedInUser={state?.linkedInUser} />
            )}
        </RegisterProvider>
    )
}

export default RegisterPage
