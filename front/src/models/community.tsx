import { UserDTO } from './users'

export interface CommunityDTO {
    id: string
    name: string
    description: string
    image: string
    isPrivate: boolean
    members: UserDTO[]
    administrators: UserDTO[]
    pendingMembers: UserDTO[]
    founder?: UserDTO
}
