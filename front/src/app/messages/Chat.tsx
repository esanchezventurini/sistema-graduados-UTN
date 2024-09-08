interface Message {
    id: string
    text: string
}

const MyMessage = ({ message }: { message: Message }) => {
    return (
        <div className="w-fit ml-auto max-w-[47%] break-words bg-optional rounded-[20px] py-2 px-3">
            {message.text}
        </div>
    )
}

const HisMessage = ({ message }: { message: Message }) => {
    return (
        <div className="w-fit max-w-[47%] break-words bg-disabled rounded-[20px] py-2 px-3">
            {message.text}
        </div>
    )
}

interface ChatProps {
    asdasd?: string
}
const Chat = ({ asdasd }: ChatProps) => {
    const myMessages: Message[] = [
        { id: '1', text: 'Hola' },
        { id: '2', text: '¿Todo bien?' },
    ]

    const hisMessages: Message[] = [
        { id: '3', text: 'Bien bien' },
        { id: '4', text: 'Mirá lo que me encontré, un lorem ipsum!' },
        {
            id: '5',
            text: 'Lorem ipsum dolor sit amet consectetur adipiscing elit congue, in metus dis consequat tristique nisl laoreet pharetra, ad elementum eros mauris id vestibulum posuere. Fames accumsan taciti tristique nascetur pellentesque rutrum dis curabitur nulla sociis semper, purus tellus tortor volutpat non vel tempor libero lacus hac gravida, enim et in massa mollis sollicitudin himenaeos fusce a quam. Faucibus malesuada luctus pellentesque tincidunt imperdiet litora class quam vestibulum aenean potenti, leo vitae justo aliquam sapien urna eu sagittis torquent sollicitudin.',
        },
    ]

    return (
        <div className="flex flex-col gap-2">
            {myMessages.map((x) => (
                <div id={x.id}>
                    <MyMessage message={x} />
                </div>
            ))}
            {hisMessages.map((x) => (
                <div id={x.id}>
                    <HisMessage message={x} />
                </div>
            ))}
        </div>
    )
}

export default Chat
