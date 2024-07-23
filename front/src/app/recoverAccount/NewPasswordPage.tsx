import { useState } from 'react'
import CustomPaper from '../../containers/Paper'
import { Divider } from '@mui/material'
import CustomInput from '../../components/TextInput'
import CustomButton from '../../components/Button'
import { useNavigate } from 'react-router-dom'
import { AppRoutes } from '../../helpers/routes'

const NewPasswordPage = () => {
    const [newPassword, setNewPassword] = useState<string>('')
    const [confirmedPassword, setConfirmedPassword] = useState<string>('')
    const navigate = useNavigate()

    return (
        <CustomPaper className="absolute top-1/2 left-1/2 -translate-x-1/2 -translate-y-1/2 w-[450px] py-6">
            <div className="flex items-center justify-center gap-6 px-2 mb-8 w-[85%]">
                <img
                    src="/logo.png"
                    alt="logo"
                    className="h-[60px]"
                />
                <span className="text-primary font-semibold text-xl">
                    Sistema de seguimiento de graduados
                </span>
            </div>
            <span className="text-secondary text-xl">Recuperar Contraseña</span>
            <Divider />
            <div className="flex flex-col gap-6 mt-8">
                <span className="text-primary text-base">Ingresa una nueva contraseña</span>
                <CustomInput
                    type="password"
                    label="Nueva Contraseña"
                    placeholder="Ingrese una nueva contraseña"
                    name="newPassword"
                    value={newPassword}
                    onChange={(e) => setNewPassword(e.target.value)}
                />
                <CustomInput
                    type="password"
                    label="Confirmar Contraseña"
                    placeholder="Confirma la nueva contraseña"
                    name="confirmedPassword"
                    value={confirmedPassword}
                    onChange={(e) => setConfirmedPassword(e.target.value)}
                />
            </div>
            <CustomButton
                text="Ingresar"
                className="w-full mt-6"
                onClick={() => navigate(AppRoutes.login)}
            />
        </CustomPaper>
    )
}

export default NewPasswordPage
