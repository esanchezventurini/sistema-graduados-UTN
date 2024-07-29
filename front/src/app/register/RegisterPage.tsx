import { useEffect, useState } from 'react'
import RegisterForm from './RegisterForm'
import UserForm from './UserForm'
import RegisterProvider from '../../context/RegisterContext'
import useSignOut from 'react-auth-kit/hooks/useSignOut'

const RegisterPage = () => {
    const [next, setNext] = useState<boolean>(false)
    const signOut = useSignOut()

    useEffect(() => {
        signOut()
    }, [signOut])

    return (
        <RegisterProvider>
            {!next ? <RegisterForm handleContinue={() => setNext(true)} /> : <UserForm />}
        </RegisterProvider>
    )
}

export default RegisterPage
