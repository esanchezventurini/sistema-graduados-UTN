import { Navigate, useParams } from 'react-router-dom'
import { CommunityDTO } from '../../models/community'
import { useEffect, useState } from 'react'
import CommunitiesService from '../../services/CommunitiesService'
import { isAdmin, isCurrentUser } from '../../helpers/utils'
import { AppRoutes } from '../../helpers/routes'
import CommunityCard from './CommunityCard'
import CustomButton from '../../components/Button'
import AddCircleOutlineIcon from '@mui/icons-material/AddCircleOutline'

const CommunityPage = () => {
    const { communityId } = useParams<{ communityId: string }>()
    const [community, setCommunity] = useState<CommunityDTO>()
    const userIsMember = () => community && community.members.some((user) => isCurrentUser(user))
    const userIsCommunityAdmin = () =>
        community && community.administrators.some((user) => isCurrentUser(user))

    useEffect(() => {
        if (!communityId) return
        new CommunitiesService().getCommunityById(communityId).then((response) => {
            if (response.status === 200) setCommunity(response.data)
        })
    }, [communityId])

    return (
        <>
            {community &&
                (!isAdmin() ? (
                    <div className="flex flex-col gap-4 w-full">
                        <CommunityCard
                            community={community}
                            userIsCommunityAdmin={userIsCommunityAdmin()}
                            userIsMember={!!userIsMember()}
                            singlePage
                        />
                        {userIsMember() && (
                            <>
                                <div className="flex gap-6 mt-2 items-center">
                                    <span className="text-2xl">Publicaciones</span>
                                    <CustomButton
                                        text={`Crear Publicación`}
                                        className="h-[36px]"
                                        // onClick={() => setIsNewPostOpen(true)}
                                        startIcon={<AddCircleOutlineIcon />}
                                        secondary
                                    />
                                </div>
                                {/* <div className="text-black flex flex-col gap-4">
                            {posts.map((post) => (
                                <CustomPaper key={post.id}>
                                    <Post
                                        info={post}
                                        setMutate={setMutate}
                                    />
                                </CustomPaper>
                            ))}
                        </div> */}
                            </>
                        )}
                    </div>
                ) : (
                    <Navigate to={AppRoutes.login} />
                ))}
        </>
    )
}

export default CommunityPage
