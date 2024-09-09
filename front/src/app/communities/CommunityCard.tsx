import { useNavigate } from 'react-router-dom'
import CustomPaper from '../../containers/Paper'
import { CommunityDTO } from '../../models/community'
import { AppRoutes } from '../../helpers/routes'
import { useState } from 'react'
import CustomModal from '../../containers/Modal'
import CommunityForm from './CommunityForm'
import MembersModal from './MembersModal'
import CustomButton from '../../components/Button'
import EditIcon from '@mui/icons-material/Edit'
import GroupAddIcon from '@mui/icons-material/GroupAdd'

interface Props {
    community: CommunityDTO
    userIsMember: boolean
    singlePage?: boolean
    userIsCommunityAdmin?: boolean
}
const CommunityCard = ({
    community,
    userIsMember,
    singlePage = false,
    userIsCommunityAdmin = false,
}: Props) => {
    const navigate = useNavigate()
    const [isEditFormOpen, setIsEditFormOpen] = useState<boolean>(false)
    const [isMembersModalOpen, setIsMembersModalOpen] = useState<boolean>(false)

    return (
        <CustomPaper
            className={`flex gap-4 overflow-hidden p-0 ${userIsMember && !singlePage ? 'cursor-pointer' : ''}`}
            onClick={() =>
                userIsMember && !singlePage
                    ? navigate(AppRoutes.community.replace(':communityId', community.id))
                    : {}
            }
        >
            <div className="shadow-default h-[150px] aspect-square">
                <img
                    alt="community"
                    src={!!community.image ? community.image : '/communityDefaultPhoto.png'}
                    className="h-full w-full object-cover"
                />
            </div>
            <div className="p-5 flex flex-col justify-between w-full">
                <span className="break-words max-w-full line-clamp-1 overflow-ellipsis text-2xl">
                    {community.name}
                </span>
                <span
                    className="break-words max-w-full line-clamp-2 overflow-ellipsis"
                    title={community.description}
                >
                    {community.description}
                </span>
                <span>
                    Comunidad {community.isPrivate ? 'privada' : 'pública'} -{' '}
                    <span
                        className={singlePage ? 'cursor-pointer hover:underline' : ''}
                        onClick={() => setIsMembersModalOpen(true)}
                    >
                        {community.members.length}{' '}
                        {community.members.length === 1 ? 'miembro' : 'miembros'}
                    </span>
                </span>
            </div>
            {userIsCommunityAdmin && singlePage && (
                <div className="w-fit flex flex-col items-end gap-2 p-5">
                    {community.pendingMembers.length >= 0 && (
                        <CustomButton
                            startIcon={<GroupAddIcon />}
                            secondary
                            className="w-[216px]"
                        >
                            {community.pendingMembers.length}{' '}
                            {community.pendingMembers.length === 1 ? 'solicitud' : 'solicitudes'} de
                            ingreso
                        </CustomButton>
                    )}
                    <CustomButton
                        startIcon={<EditIcon />}
                        secondary
                        className="w-fit"
                        onClick={() => setIsEditFormOpen(true)}
                    >
                        Editar
                    </CustomButton>
                </div>
            )}
            <CustomModal
                isOpen={isEditFormOpen}
                handleClose={() => setIsEditFormOpen(false)}
            >
                <CommunityForm
                    info={community}
                    handleClose={() => setIsEditFormOpen(false)}
                />
            </CustomModal>
            <CustomModal
                isOpen={isMembersModalOpen}
                handleClose={() => setIsMembersModalOpen(false)}
            >
                <MembersModal
                    handleClose={() => setIsMembersModalOpen(false)}
                    isCommunityAdmin={userIsCommunityAdmin}
                    community={community}
                />
            </CustomModal>
        </CustomPaper>
    )
}

export default CommunityCard
