import { useEffect, useState } from 'react'
import CustomPaper from '../../containers/Paper'
import { UserCredential, UserDTO } from '../../models/users'
import UserService from '../../services/UserService'
import { dateFormatter, isAdmin } from '../../helpers/utils'
import { Navigate } from 'react-router-dom'
import { AppRoutes } from '../../helpers/routes'

const CredentialPage = () => {
    const [user, setUser] = useState<UserDTO>()
    const [userCredential, setUserCredential] = useState<UserCredential>()

    const university = 'Universidad Tecnológica Nacional (UTN)'

    useEffect(() => {
        new UserService().getCurrentUser().then((response) => {
            if (response.status !== 200) return
            setUser(response.data)
        })
    }, [])

    useEffect(() => {
        if (!user) return
        new UserService().getCredential(user.id, university).then((response) => {
            if (response.status !== 200) return
            setUserCredential(response.data)
        })
    }, [user])

    return (
        <>
            {!isAdmin() ? (
                <div className="w-full h-[calc(100vh-132px)] flex justify-center items-center text-secondary">
                    {userCredential ? (
                        <CustomPaper className="min-w-[550px] max-w-[45vw] h-fit p-0 overflow-hidden">
                            <div className="bg-primary h-8 w-full" />
                            <div className="flex flex-col p-10 h-full">
                                <div className="flex gap-4 items-center">
                                    <img
                                        src="/logo.png"
                                        alt="logo"
                                        className="h-16"
                                    />
                                    <span className="text-5xl font-bold">SiSeG</span>
                                </div>
                                <div className="flex justify-between items-center">
                                    <div className="flex gap-6 items-center">
                                        <img
                                            src={userCredential.image}
                                            alt="user"
                                            className="h-32 rounded-[100%] outline outline-1 outline-secondary"
                                        />
                                        <div className="flex flex-col justify-center gap-2">
                                            <span className="text-3xl font-bold">{`${userCredential.firstName} ${userCredential.lastName}`}</span>
                                            <span className="text-xl">{`${userCredential.documentType} ${userCredential.documentValue}`}</span>
                                        </div>
                                    </div>
                                    <img
                                        src={`data:image/png;base64,${userCredential.qrCodeImage}`}
                                        alt="qr"
                                        className="h-44"
                                    />
                                </div>
                                <div className="flex flex-col gap-1">
                                    <span className="text-lg">
                                        <b>Institución: </b>
                                        {userCredential.university}
                                    </span>
                                    <span className="text-lg">
                                        <b>Carrera: </b>
                                        {userCredential.career}
                                    </span>
                                    <span className="text-lg">
                                        <b>Fecha de graduación: </b>
                                        {dateFormatter(new Date(userCredential.dayOfGraduated))}
                                    </span>
                                </div>
                                <div className="flex flex-col gap-1 mt-5">
                                    <span className="text-sm">
                                        <b>Código de validación: </b>
                                        {userCredential.token}
                                    </span>
                                    <span className="text-sm">
                                        {`Esta credencial puede ser validada ingresando a ${process.env.REACT_APP_BASE_URL}${AppRoutes.validateCredential} y completando el código de validación, o bien escaneando el código QR, que ya tiene al código precargado.`}
                                    </span>
                                </div>
                            </div>
                            <div className="bg-primary h-8 w-full" />
                        </CustomPaper>
                    ) : (
                        <CustomPaper className="w-[50vw] flex flex-col gap-4">
                            <span className="font-bold text-2xl">
                                Hubo un error al obtener la credencial.
                            </span>
                            <span className="text-xl">
                                Probablemente se deba a que no se encontró entre su historial
                                educativo a la graduación de la institución: <b>{university}</b>
                            </span>
                            <span className="text-lg">
                                En caso de tener su graduación correctamente cargada, contacte a un
                                administrador.
                            </span>
                        </CustomPaper>
                    )}
                </div>
            ) : (
                <Navigate to={AppRoutes.login} />
            )}
        </>
    )
}

export default CredentialPage
