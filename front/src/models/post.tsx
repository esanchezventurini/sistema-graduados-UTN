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
    event: boolean
    benefit: boolean
    dayOfTheEvent: string
    attendees: UserDTO[]
    link: string
}

export class SimplePostDTO {
    title: string
    content: string
    image: null | string
    dayOfEvent: string = ''
    event: boolean = false
    link: string = ''

    constructor(info: PostDTO) {
        this.title = info.title
        this.content = info.content
        this.image = info.image
        this.dayOfEvent = info.dayOfTheEvent
        this.event = info.event
        this.link = info.link
    }
}
