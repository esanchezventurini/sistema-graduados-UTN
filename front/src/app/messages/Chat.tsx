import { useCallback, useEffect, useState } from 'react'
import { useStompClient, useSubscription } from 'react-stomp-hooks'
import { ChatMessage } from '../../models/chat'
import ChatService from '../../services/ChatService'
import CustomInput from '../../components/TextInput'
import CustomIconButton from '../../components/IconButton'
import SendIcon from '@mui/icons-material/Send'
import dayjs from 'dayjs'
import { scrollToChildInsideParent, sortDates } from '../../helpers/utils'

interface ChatProps {
    thisUserId: string
    otherUserId: string
}
const Chat = ({ thisUserId, otherUserId }: ChatProps) => {
    const [currentMessage, setCurrentMesage] = useState<string>('')
    const [messages, setMessages] = useState<ChatMessage[]>([])
    const client = useStompClient()

    useEffect(() => {
        scrollToChildInsideParent('messageList', 'lastMessage')
    }, [messages])

    useEffect(() => {
        new ChatService().getChat(thisUserId, otherUserId).then((response) => {
            if (response.status !== 200) return
            setMessages(response.data)
        })
    }, [otherUserId, thisUserId])

    const onMessageReceived = (message: ChatMessage) => {
        console.log('recibi mensaje')
        if (message.senderId === otherUserId) {
            setMessages((prev) => [...prev, message])
        }
    }
    useSubscription(`/user/${thisUserId}/queue/messages`, (payload) =>
        onMessageReceived(JSON.parse(payload.body)),
    )

    const sendMessage = useCallback(() => {
        if (!currentMessage || currentMessage === '' || !client) return

        const newMessage = {
            senderId: thisUserId,
            recipientId: otherUserId,
            content: currentMessage.trim(),
            timestamp: dayjs().format('YYYY-MM-DD[T]HH:mm:ss'),
        } as ChatMessage
        setCurrentMesage('')

        new ChatService().sendMessage(newMessage).then((response) => {
            client.publish({
                destination: '/app/chat',
                body: JSON.stringify(newMessage),
            })
            setMessages((prev) => [...prev, newMessage])
        })
    }, [client, currentMessage, otherUserId, thisUserId])

    const enterPress = useCallback(
        (event: KeyboardEvent) => {
            if (event.key === 'Enter') {
                event.preventDefault()
                sendMessage()
            }
        },
        [sendMessage],
    )

    useEffect(() => {
        window.addEventListener('keydown', enterPress)
        return () => window.removeEventListener('keydown', enterPress)
    }, [enterPress])

    const MessageBubble = ({ message }: { message: ChatMessage }) => {
        const extraStyles = message.senderId === thisUserId ? 'bg-optional ml-auto' : 'bg-disabled'
        return (
            <div
                className={`w-fit max-w-[47%] break-words ${extraStyles} rounded-[20px] py-2 px-3`}
            >
                {message.content}
            </div>
        )
    }

    return (
        <div className="flex flex-col gap-4 h-full">
            <div
                className="flex flex-col gap-[6px] h-[66vh] overflow-y-auto px-4"
                id="messageList"
            >
                {messages
                    .sort((x, y) => sortDates(new Date(y.timestamp), new Date(x.timestamp)))
                    .map((x, index) => (
                        <div key={'message' + index.toString()}>
                            <MessageBubble message={x} />
                        </div>
                    ))}
                <div id="lastMessage" />
            </div>
            <div className="w-full flex gap-4">
                <CustomInput
                    placeholder="Ingrese un mensaje"
                    className="w-full"
                    value={currentMessage}
                    onChange={(e) => setCurrentMesage(e.target.value)}
                    multiline
                />
                <CustomIconButton
                    icon={<SendIcon />}
                    className="px-4"
                    onClick={sendMessage}
                />
            </div>
        </div>
    )
}

export default Chat
