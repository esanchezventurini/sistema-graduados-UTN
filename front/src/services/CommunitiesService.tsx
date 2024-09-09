import { ApiRoutes } from '../helpers/routes'
import { CommunityDTO } from '../models/community'
import fetchApi from './fetchApi'

const baseUrl = `${process.env.REACT_APP_API_URL}/api/communities`

class CommunitiesService {
    getAllCommunities = async () => {
        return fetchApi(`${baseUrl}${ApiRoutes.communities.getAll}`, {
            method: 'GET',
        })
    }

    getPublicCommunities = async () => {
        return fetchApi(`${baseUrl}${ApiRoutes.communities.getPublic}`, {
            method: 'GET',
        })
    }

    getCommunityById = async (id: string) => {
        return fetchApi(`${baseUrl}${ApiRoutes.communities.getById.replace(':id', id)}`, {
            method: 'GET',
        })
    }

    getMyCommunities = async () => {
        return fetchApi(`${baseUrl}${ApiRoutes.communities.getMine}`, {
            method: 'GET',
        })
    }

    getMyPendingRequests = async () => {
        return fetchApi(`${baseUrl}${ApiRoutes.communities.getMyPendingRequests}`, {
            method: 'GET',
        })
    }

    createCommunity = async (body: CommunityDTO) => {
        return fetchApi(`${baseUrl}${ApiRoutes.communities.create}`, {
            method: 'POST',
            body: JSON.stringify(body),
        })
    }

    editCommunity = async (body: CommunityDTO) => {
        return fetchApi(`${baseUrl}${ApiRoutes.communities.edit.replace(':id', body.id)}`, {
            method: 'PUT',
            body: JSON.stringify(body),
        })
    }

    removeMember = async (userId: string, communityId: string) => {
        return fetchApi(
            `${baseUrl}${ApiRoutes.communities.removeMember.replace(':userId', userId).replace(':communityId', communityId)}`,
            {
                method: 'DELETE',
            },
        )
    }

    // getPosts: '/:id/posts',
    // createPost: '/:id/posts',
    // requestJoin: '/:id/pendingMembers',
    // addMember: '/:id/members',
    // rejectRequest: '/:communityId/pendingMembers/:userId',
}

export default CommunitiesService
