import { useEffect, useState } from 'react'
import RegisterForm from './RegisterForm'
import UserForm from './UserForm'
import RegisterProvider from '../../context/RegisterContext'
import { useLocation } from 'react-router-dom'
import useLogout from '../../hooks/useLogout'

const RegisterPage = () => {
    const [next, setNext] = useState<boolean>(false)
    const { state } = useLocation()
    const logout = useLogout()

    useEffect(() => {
        logout()
    }, [logout])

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
