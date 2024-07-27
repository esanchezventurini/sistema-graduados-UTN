import { useContext } from 'react'
import { RecoverPasswordContext } from '../context/RecoverPasswordContext'

const useRecoverPassword = () => {
    return useContext(RecoverPasswordContext)
}

export default useRecoverPassword
