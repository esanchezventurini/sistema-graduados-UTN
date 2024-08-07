import { CommunityDTO } from './community'
import { UserDTO } from './users'

export interface CommentDTO {
    id: string
    user: UserDTO
    content: string
    dateCreated: string
    edited: boolean
}

export interface LikeDTO {
    user: UserDTO
}

export interface PostDTO {
    id: string
    title: string
    content: string
    image: string
    author: UserDTO
    dateCreated: string
    comments: CommentDTO[]
    likes: LikeDTO[]
    status: number
    rejectionReason: string
    edited: boolean
    createdByAdmin: boolean
    community: CommunityDTO
}

export class SimplePostDTO {
    title: string
    content: string
    image: null | string

    constructor(info: PostDTO) {
        this.title = info.title
        this.content = info.content
        this.image = info.image
    }
}
