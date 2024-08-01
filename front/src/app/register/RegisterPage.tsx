import { useEffect, useState } from 'react'
import RegisterForm from './RegisterForm'
import UserForm from './UserForm'
import RegisterProvider from '../../context/RegisterContext'
import useSignOut from 'react-auth-kit/hooks/useSignOut'
import { useLocation } from 'react-router-dom'

const RegisterPage = () => {
    const [next, setNext] = useState<boolean>(false)
    const { state } = useLocation()
    const signOut = useSignOut()

    useEffect(() => {
        signOut()
    }, [signOut])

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
