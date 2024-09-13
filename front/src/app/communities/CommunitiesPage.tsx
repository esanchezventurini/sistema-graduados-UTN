import { Navigate } from 'react-router-dom'
import { AppRoutes } from '../../helpers/routes'
import { isAdmin, isCurrentUser } from '../../helpers/utils'
import { useEffect, useState } from 'react'
import { CommunityDTO } from '../../models/community'
import CustomTabs, { CustomTab } from '../../containers/Tabs'
import CommunitiesService from '../../services/CommunitiesService'
import CommunityCard from './CommunityCard'
import CommunityForm from './CommunityForm'
import CustomButton from '../../components/Button'
import AddCircleOutlineIcon from '@mui/icons-material/AddCircleOutline'
import CustomModal from '../../containers/Modal'

const CommunitiesPage = () => {
    const [selectedTab, setSelectedTab] = useState<string>('Mis comunidades')
    const [myCommunities, setMyCommunities] = useState<CommunityDTO[]>([])
    const [myPendingRequests, setMyPendingRequests] = useState<CommunityDTO[]>([])
    const [publicCommunities, setPublicCommunities] = useState<CommunityDTO[]>([])
    const [isCommunityFormOpen, setIsCommunityFormOpen] = useState<boolean>(false)
    const [mutate, setMutate] = useState<boolean>(false)

    useEffect(() => {
        const communitiesService = new CommunitiesService()
        communitiesService.getMyCommunities().then((response) => {
            if (response.status !== 200) return
            setMyCommunities(response.data)
        })
        communitiesService.getMyPendingRequests().then((response) => {
            if (response.status !== 200) return
            setMyPendingRequests(response.data)
        })
        communitiesService.getPublicCommunities().then((response) => {
            if (response.status !== 200) return
            setPublicCommunities(response.data)
        })
    }, [mutate])

    const communitiesList = (communities: CommunityDTO[], emptyMessage: string) => {
        const userIsMember = (community: CommunityDTO) =>
            community.members.some((user) => isCurrentUser(user))

        return (
            <div className="flex flex-col w-full gap-4 -mt-4">
                <CustomButton
                    startIcon={<AddCircleOutlineIcon />}
                    className="w-fit"
                    secondary
                    onClick={() => setIsCommunityFormOpen(true)}
                >
                    Crear comunidad
                </CustomButton>
                {communities.length > 0 ? (
                    <div className="flex flex-col gap-4">
                        {communities.map((x) => (
                            <div key={x.id}>
                                <CommunityCard
                                    community={x}
                                    userIsMember={userIsMember(x)}
                                    mutate={mutate}
                                    setMutate={setMutate}
                                />
                            </div>
                        ))}
                    </div>
                ) : (
                    emptyMessage
                )}
            </div>
        )
    }

    const tabs: CustomTab[] = [
        {
            value: 'Mis comunidades',
            label: <div className="flex gap-1 items-center">Mis comunidades</div>,
            content: communitiesList(myCommunities, 'No perteneces a ninguna comunidad aún'),
        },
        {
            value: 'Solicitudes pendientes',
            label: <div className="flex gap-1 items-center">Solicitudes pendientes</div>,
            content: communitiesList(
                myPendingRequests,
                'No tienes ninguna solicitud de ingreso pendiente',
            ),
        },
        {
            value: 'Comunidades públicas',
            label: <div className="flex gap-1 items-center">Comunidades públicas</div>,
            content: communitiesList(publicCommunities, 'No se encontraron comunidades públicas'),
        },
    ]

    return (
        <>
            {isAdmin() ? (
                <Navigate to={AppRoutes.news} />
            ) : (
                <>
                    <CustomTabs
                        tabs={tabs}
                        value={selectedTab}
                        setValue={setSelectedTab}
                        gap={4}
                        type="buttons"
                        fullWidth
                    />
                    <CustomModal
                        isOpen={isCommunityFormOpen}
                        handleClose={() => setIsCommunityFormOpen(false)}
                    >
                        <CommunityForm
                            handleClose={() => setIsCommunityFormOpen(false)}
                            mutate={mutate}
                            setMutate={setMutate}
                        />
                    </CustomModal>
                </>
            )}
        </>
    )
}

export default CommunitiesPage
