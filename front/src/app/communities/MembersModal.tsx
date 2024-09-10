import { useNavigate } from 'react-router-dom'
import { CommunityDTO } from '../../models/community'
import { IconButton } from '@mui/material'
import ClearIcon from '@mui/icons-material/Clear'
import AvatarEditor from 'react-avatar-editor'
import { AppRoutes } from '../../helpers/routes'
import CustomIconButton from '../../components/IconButton'
import DeleteIcon from '@mui/icons-material/Delete'
import { isCurrentUser } from '../../helpers/utils'
import CommunitiesService from '../../services/CommunitiesService'
import CustomModal from '../../containers/Modal'
import ConfirmationModal from '../../components/Modal/ConfirmationModal'
import { useState } from 'react'
import { UserDTO } from '../../models/users'
// import RemoveModeratorIcon from '@mui/icons-material/RemoveModerator'
// import AddModeratorIcon from '@mui/icons-material/AddModerator'

interface Props {
    community: CommunityDTO
    handleClose: () => void
    isCommunityAdmin: boolean
}
const MembersModal = ({ community, handleClose, isCommunityAdmin }: Props) => {
    const [isModalOpen, setIsModalOpen] = useState<boolean>(false)
    const [selectedMember, setSelectedMember] = useState<string>()
    const [members, setMembers] = useState<UserDTO[]>(community.members)
    const navigate = useNavigate()

    const deleteMember = (id: string) => {
        new CommunitiesService().removeMember(id, community.id).then((response) => {
            setIsModalOpen(false)
            if (response.status !== 200) return
            if (members.length === 1) handleClose()
            setMembers((prev) => prev.filter((x) => x.id !== id))
        })
    }

    return (
        <div className="flex flex-col w-[25vw] gap-2">
            <div className="flex items-center">
                <label className="text-secondary font-semibold">Miembros de {community.name}</label>
                <IconButton
                    onClick={handleClose}
                    className="ml-auto p-0 text-primary"
                >
                    <ClearIcon />
                </IconButton>
            </div>
            <div className="flex flex-col gap-1 max-h-64 overflow-y-auto">
                {members.map((user) => (
                    <div
                        key={user.email}
                        className="flex mt-2 justify-between bg-light rounded-[20px] p-2 shadow box-border -:w-full"
                    >
                        <div className="flex gap-4 items-center">
                            <div
                                onClick={() => navigate(AppRoutes.user.replace(':userId', user.id))}
                                className="cursor-pointer"
                            >
                                <AvatarEditor
                                    image={user.picture}
                                    height={40}
                                    width={40}
                                    border={0}
                                    className="z-1 rounded-full pointer-events-none"
                                />
                            </div>
                            <span
                                onClick={() => navigate(AppRoutes.user.replace(':userId', user.id))}
                                className="cursor-pointer hover:underline"
                            >
                                {user.firstName + ' ' + user.lastName}
                            </span>
                        </div>
                        <div className="flex gap-4">
                            {!isCurrentUser(user) && isCommunityAdmin && (
                                <CustomIconButton
                                    icon={<DeleteIcon />}
                                    title="Eliminar miembro"
                                    onClick={() => {
                                        setSelectedMember(user.id)
                                        setIsModalOpen(true)
                                    }}
                                />
                            )}
                            {/* {community.administrators.some((x) => x.id === user.id) ? (
                                <CustomIconButton
                                    icon={<RemoveModeratorIcon />}
                                    title="Quitar administrador"
                                />
                            ) : (
                                <CustomIconButton
                                    icon={<AddModeratorIcon />}
                                    title="Hacer administrador"
                                />
                            )} */}
                        </div>
                    </div>
                ))}
            </div>
            <CustomModal
                isOpen={isModalOpen}
                handleClose={() => setIsModalOpen(false)}
            >
                <ConfirmationModal
                    title="¿Estás seguro de eliminar a este miembro?"
                    subtitle="Esta acción es irreversible"
                    confirm={() => (selectedMember ? deleteMember(selectedMember) : {})}
                    close={() => setIsModalOpen(false)}
                />
            </CustomModal>
        </div>
    )
}

export default MembersModal
