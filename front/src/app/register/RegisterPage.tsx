import { useState } from 'react'
import RegisterForm from './RegisterForm'
import UserForm from './UserForm'
import RegisterProvider from '../../context/RegisterContext'

const RegisterPage = () => {
    const [next, setNext] = useState<boolean>(false)

    return (
        <RegisterProvider>
            {!next ? <RegisterForm handleContinue={() => setNext(true)} /> : <UserForm />}
        </RegisterProvider>
    )
}

export default RegisterPage
