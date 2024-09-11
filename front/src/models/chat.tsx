import { UserDTO } from './users'

export interface ChatMessage {
    id?: string
    chatId?: string
    senderId: string
    recipientId: string
    content: string
    timestamp: string
}

export interface LastChatInfo {
    recipient: UserDTO
    lastMessage?: ChatMessage
    sentByMe: boolean
}
