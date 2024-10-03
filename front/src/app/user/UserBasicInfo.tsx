import CustomPaper from '../../containers/Paper'
import { UserDTO } from '../../models/users'
import CustomButton from '../../components/Button'
import EditIcon from '@mui/icons-material/Edit'
import EmailIcon from '@mui/icons-material/Email'
import { useContext, useEffect, useState } from 'react'
import CustomModal from '../../containers/Modal'
import UpdateUserInfo from './UpdateUserInfo'
import { isAdmin } from '../../helpers/utils'
import { useNavigate } from 'react-router-dom'
import { AppRoutes } from '../../helpers/routes'
import { IconButton } from '@mui/material'
import LinkedInIcon from '@mui/icons-material/LinkedIn'
import FileDownloadIcon from '@mui/icons-material/FileDownload'
import { RegisterContext } from '../../context/RegisterContext'
import UserService from '../../services/UserService'
import { PDFDownloadLink } from '@react-pdf/renderer'
import PDF from '../job/PDF'

interface Props {
    user: UserDTO
    self: boolean
}
const UserBasicInfo = ({ user, self }: Props) => {
    const [isUpdateInfoOpen, setIsUpdateInfoOpen] = useState<boolean>(false)
    const navigate = useNavigate()
    const { registerInfo, personalInfo, professionalInfo, educationalInfo } =
        useContext(RegisterContext)

    const jobSummary = () => {
        const lastJob =
            user.workHistories.find((x) => x.currentJob) ??
            user.workHistories
                .sort((x, y) => new Date(x.endDate).getTime() - new Date(y.endDate).getTime())
                .at(0)!

        return lastJob
            ? `${lastJob.jobTitle}${lastJob.currentJob ? ` - ${lastJob.employerName}` : ''}`
            : ''
    }

    return (
        <CustomPaper className="h-[208px] flex p-0 overflow-hidden text-primary relative">
            <div className="rounded-l-default aspect-square h-48 border-solid border-[8px] border-white shadow-default">
                <img
                    alt="userImage"
                    src={user.picture && user.picture !== '' ? user.picture : '/user.jpg'}
                    className="rounded-l-[14px]"
                    width="100%"
                    height="100%"
                />
            </div>
            <div className="flex w-[60%] justify-between px-24 py-10 text-2xl">
                <div className="flex flex-col justify-around h-full">
                    <span className="font-bold text-4xl">
                        {user.firstName + ' ' + user.lastName}
                    </span>
                    <div className="flex flex-col gap-1">
                        <span>{jobSummary()}</span>
                        <span className="text-xl">
                            {user.livesAbroad ? 'Viviendo en el extranjero' : user.nationality}
                        </span>
                    </div>
                </div>
                <div className="flex flex-col gap-2 py-3 h-full">
                    <span className="font-semibold">Información de contacto</span>
                    <div className="flex flex-col gap-2">
                        <div className="flex flex-col gap-1 text-xl">
                            <span>Email: {user.email}</span>
                            {user.urlUserLinkedIn && (
                                <div className="flex gap-1 items-center">
                                    <span>Contacto:</span>
                                    <IconButton
                                        className="hover:bg-transparent p-0 text-linkedin"
                                        onClick={() => {
                                            window.location.href = user.urlUserLinkedIn as string
                                        }}
                                        title="LinkedIn"
                                    >
                                        <LinkedInIcon fontSize="large" />
                                    </IconButton>
                                </div>
                            )}
                        </div>
                    </div>
                </div>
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
                />
            </CustomModal>
        </CustomPaper>
    )
}

export default UserBasicInfo
