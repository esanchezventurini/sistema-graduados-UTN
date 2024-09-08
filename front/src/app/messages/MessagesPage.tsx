import { Divider } from '@mui/material'
import CustomPaper from '../../containers/Paper'
import Chat from './Chat'

const MessagesPage = () => {
    return (
        <CustomPaper className="flex h-[calc(100vh-132px)] w-full p-0 overflow-hidden">
            <div className="h-full w-[30%] shadow-[1px_0px_16px_0px_rgba(31,_34,_50,_0.25)] p-5 flex flex-col gap-4">
                <span>lista de usuarios con los que tuve mensajes</span>
                <span>al seleccionar uno, aparece el chat con él a la derecha</span>
                <span>todavia no está implementado, pongo un chat ejemplo</span>
            </div>
            <div className="h-full w-full flex flex-col">
                <div className="flex gap-4 px-6 py-4 items-center">
                    <img
                        src="/user.jpg"
                        alt="chatter"
                        className="h-12 w-12 rounded-[100%]"
                    />
                    <span className="text-lg">Usuario seleccionado para chatear</span>
                </div>
                <Divider />
                <div className="py-5 px-8">
                    <Chat />
                </div>
            </div>
        </CustomPaper>
    )
}

export default MessagesPage
