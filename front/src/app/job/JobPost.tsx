import { Dispatch, SetStateAction, useState } from 'react'
import { JobPostDTO } from '../../models/post'
import { IconButton } from '@mui/material'
import AvatarEditor from 'react-avatar-editor'
import EditIcon from '@mui/icons-material/Edit'
import DeleteIcon from '@mui/icons-material/Delete'
import MenuDropdown, { MenuOption } from '../../components/MenuDropdown'
import CustomModal from '../../containers/Modal'
import JobPostModal from '../../components/Modal/JobPostModal'
import TextModal from '../../components/Modal/TextModal'
import { dateFormatter, isAdmin, translateEnumJobPeriodToString } from '../../helpers/utils'
import JobService from '../../services/JobService'
import { enqueueSnackbar } from 'notistack'
import HowToRegIcon from '@mui/icons-material/HowToReg'
import PostulationModal from '../../components/Modal/PostulationModal'

interface Props {
    info: JobPostDTO
    mutate: boolean
    setMutate: Dispatch<SetStateAction<boolean>>
}

const JobPost = ({ info, mutate, setMutate }: Props) => {
    const [isNewPostOpen, setIsNewPostOpen] = useState<boolean>(false)
    const [isDeletePostOpen, setIsDeletePostOpen] = useState<boolean>(false)
    const [isPostulatePostOpen, setIsPostulatePostOpen] = useState<boolean>(false)

    const options: MenuOption[] = [
        {
            title: 'Editar',
            icon: (
                <IconButton className="pointer-events-none">
                    <EditIcon />
                </IconButton>
            ),
            action: () => setIsNewPostOpen(true),
        },
        {
            title: 'Eliminar',
            icon: (
                <IconButton className="pointer-events-none">
                    <DeleteIcon />
                </IconButton>
            ),
            action: () => setIsDeletePostOpen(true),
        },
    ]

    const handleDelete = async () => {
        const response = await new JobService().deleteJobPost(info.id)

        if (response.status === 200) {
            enqueueSnackbar('Oferta Laboral eliminada', {
                variant: 'success',
                autoHideDuration: 6000,
            })
            setMutate((prev) => !prev)
        } else {
            enqueueSnackbar('Error inesperado', {
                variant: 'error',
                autoHideDuration: 6000,
            })
        }
    }

    return (
        <>
            <div className="flex flex-col gap-4">
                <div className="flex gap-4 justify-between">
                    <div className="flex gap-4 items-center">
                        <AvatarEditor
                            image={info.companyLogo}
                            height={40}
                            width={40}
                            border={0}
                            className="z-1 rounded-full pointer-events-none"
                        />
                        <div className="flex flex-col">
                            <span>{info.company}</span>
                            {isAdmin() && <span className="text-xs">{info.contact}</span>}
                            <span className="text-xs">{info.location}</span>
                        </div>
                    </div>
                    {isAdmin() ? (
                        <MenuDropdown options={options} />
                    ) : (
                        <IconButton onClick={() => setIsPostulatePostOpen(true)}>
                            <HowToRegIcon />
                        </IconButton>
                    )}
                </div>
                <span className={`block break-words max-w-full text-2xl`}>{info.title}</span>
                <span className={`block break-words max-w-full`}>{info.description}</span>
                <div className="grid grid-cols-2 gap-4">
                    <span className={`block break-words max-w-full`}>
                        Modalidad: {info.modality ? 'Remota' : 'Presencial'}
                    </span>
                    <span className={`block break-words max-w-full`}>
                        Fecha Límite: {dateFormatter(new Date(info.finishDate))}
                    </span>
                    <span className={`block break-words max-w-full`}>
                        Pago: {info.salary.amount} {info.salary.currency}
                    </span>
                    <span className={`block break-words max-w-full`}>
                        Jornada Laboral: {translateEnumJobPeriodToString(info.salary.period)}
                    </span>
                </div>
                <span className={`block break-words max-w-full`}>
                    Requerimientos: {info.abilities.join(', ')}
                </span>
            </div>
            <CustomModal
                isOpen={isNewPostOpen}
                handleClose={() => setIsNewPostOpen(false)}
            >
                <JobPostModal
                    info={info}
                    setMutate={setMutate}
                    handleClose={() => setIsNewPostOpen(false)}
                />
            </CustomModal>
            <CustomModal
                isOpen={isDeletePostOpen}
                handleClose={() => setIsDeletePostOpen(false)}
            >
                <TextModal
                    title={'Eliminar Oferta Laboral'}
                    content={'¿Estás seguro que deseas eliminar esta oferta laboral?'}
                    onAction={() => {
                        handleDelete()
                    }}
                    onClose={() => setIsDeletePostOpen(false)}
                />
            </CustomModal>
            <CustomModal
                isOpen={isPostulatePostOpen}
                handleClose={() => setIsPostulatePostOpen(false)}
            >
                <PostulationModal
                    postId={info.id}
                    mutate={mutate}
                    setMutate={setMutate}
                    handleClose={() => setIsPostulatePostOpen(false)}
                />
            </CustomModal>
        </>
    )
}

export default JobPost
