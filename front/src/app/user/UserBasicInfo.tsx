import CustomPaper from '../../containers/Paper'
import { UserDTO } from '../../models/users'
import CustomButton from '../../components/Button'
import EditIcon from '@mui/icons-material/Edit'
import EmailIcon from '@mui/icons-material/Email'
import { useState } from 'react'
import CustomModal from '../../containers/Modal'
import UpdateUserInfo from './UpdateUserInfo'
import { isAdmin } from '../../helpers/utils'
import { useNavigate } from 'react-router-dom'
import { AppRoutes } from '../../helpers/routes'
import LinkedInIcon from '@mui/icons-material/LinkedIn'
import FileDownloadIcon from '@mui/icons-material/FileDownload'
import { PDFDownloadLink } from '@react-pdf/renderer'
import PDF from '../job/PDF'
import { AppConfig } from '../../models/shared'

interface Props {
    user: UserDTO
    self: boolean
    config?: AppConfig
}
const UserBasicInfo = ({ user, self, config }: Props) => {
    const [isUpdateInfoOpen, setIsUpdateInfoOpen] = useState<boolean>(false)
    const navigate = useNavigate()

    const getLastJob = () =>
        user.workHistories.find((x) => x.currentJob) ??
        user.workHistories
            .sort((x, y) => new Date(x.endDate).getTime() - new Date(y.endDate).getTime())
            .at(0)!

    return (
        <CustomPaper className="h-[208px] flex p-0 overflow-hidden text-primary relative">
            <div className="rounded-l-default aspect-square h-48 border-solid border-[8px] border-white shadow-default">
                <img
                    alt="userImage"
                    src={user.picture && user.picture !== '' ? user.picture : '/adminPhoto.png'}
                    className="rounded-l-[14px]"
                    width="100%"
                    height="100%"
                />
            </div>
            <div className="flex gap-2 w-full justify-between">
                <div className="flex text-2xl justify-between min-w-[70%] max-w-[85%]">
                    <div className="flex flex-col justify-center gap-4 h-full text-xl pl-10 w-[60%]">
                        <span
                            className="font-bold text-3xl line-clamp-2"
                            title={user.firstName + ' ' + user.lastName}
                        >
                            {user.firstName + ' ' + user.lastName}
                        </span>
                        <div className="flex flex-col gap-1">
                            <span
                                title={getLastJob()?.jobTitle}
                                className="line-clamp-1"
                            >
                                {getLastJob()?.jobTitle}
                            </span>
                            <span
                                title={getLastJob()?.currentJob ? getLastJob().employerName : ''}
                                className="line-clamp-1"
                            >
                                {getLastJob()?.currentJob ? getLastJob().employerName : ''}
                            </span>
                            <span className="text-xl">
                                {user.livesAbroad ? 'Viviendo en el extranjero' : user.nationality}
                            </span>
                        </div>
                    </div>
                    <div className="flex flex-col justify-center gap-4 h-full max-w-[400px]">
                        <span className="font-semibold">Información de contacto</span>
                        <div className="flex flex-col gap-3 text-xl">
                            <span
                                title={user.email}
                                className="break-words line-clamp-2"
                            >
                                Email: {user.email}
                            </span>
                            {user.urlUserLinkedIn && (
                                <div className="flex gap-2 items-center">
                                    <span>Contacto:</span>
                                    <a
                                        href={`${user.urlUserLinkedIn.startsWith('http') ? '' : '///'}${user.urlUserLinkedIn}`}
                                        target="_blank"
                                        rel="noreferrer"
                                        className="hover:bg-transparent p-0 -mb-1 text-linkedin"
                                    >
                                        <LinkedInIcon fontSize="large" />
                                    </a>
                                </div>
                            )}
                        </div>
                    </div>
                </div>
                {!isAdmin() && (
                    <div className="pr-5 pt-5 w-fit">
                        {self ? (
                            <CustomButton
                                startIcon={<EditIcon />}
                                text="Actualizar perfil"
                                onClick={() => setIsUpdateInfoOpen(true)}
                                secondary
                                className="w-[165px]"
                            />
                        ) : (
                            <CustomButton
                                startIcon={<EmailIcon />}
                                text="Enviar mensaje"
                                onClick={() =>
                                    navigate(AppRoutes.messages.replace(':userId', user.id), {
                                        state: { messageTo: user },
                                    })
                                }
                                secondary
                                className="w-[160px]"
                            />
                        )}
                    </div>
                )}
            </div>
            {!isAdmin() && (
                <div className="absolute right-0 p-5">
                    {self ? (
                        <div className="flex flex-col gap-2">
                            <CustomButton
                                startIcon={<EditIcon />}
                                text="Actualizar"
                                onClick={() => setIsUpdateInfoOpen(true)}
                                secondary
                            />
                            <PDFDownloadLink
                                document={<PDF user={user} />}
                                fileName="profile.pdf"
                            >
                                <CustomButton
                                    startIcon={<FileDownloadIcon />}
                                    text="Descargar"
                                    secondary
                                />
                            </PDFDownloadLink>
                        </div>
                    ) : (
                        <CustomButton
                            startIcon={<EmailIcon />}
                            text="Enviar mensaje"
                            onClick={() =>
                                navigate(AppRoutes.messages.replace(':userId', user.id), {
                                    state: { messageTo: user },
                                })
                            }
                            secondary
                        />
                    )}
                </div>
            )}
            <CustomModal
                isOpen={isUpdateInfoOpen}
                handleClose={() => setIsUpdateInfoOpen(false)}
            >
                <UpdateUserInfo
                    user={user}
                    handleClose={() => setIsUpdateInfoOpen(false)}
                    config={config}
                />
            </CustomModal>
        </CustomPaper>
    )
}

export default UserBasicInfo
