import { Divider } from '@mui/material'
import CustomPaper from '../../containers/Paper'
import Chat from './Chat'
import { StompSessionProvider } from 'react-stomp-hooks'
import { useEffect, useState } from 'react'
import { UserDTO } from '../../models/users'
import UserService from '../../services/UserService'
import { Navigate, useParams } from 'react-router-dom'
import { AppRoutes } from '../../helpers/routes'
import { isAdmin } from '../../helpers/utils'

const MessagesPage = () => {
    const { userId } = useParams<{ userId: string }>()
    const [user, setUser] = useState<UserDTO>()
    const [me, setMe] = useState<UserDTO>()

    useEffect(() => {
        if (!userId) return
        new UserService().getUserById(userId).then((response) => {
            if (response.status !== 200) return
            setUser(response.data)
        })
        new UserService().getCurrentUser().then((response) => {
            if (response.status !== 200) return
            setMe(response.data)
        })
    }, [userId])

    return (
        <StompSessionProvider url={`${process.env.REACT_APP_API_URL}/ws`}>
            {isAdmin() ? (
                <Navigate to={AppRoutes.login} />
            ) : (
                <>
                    {user && userId && me && (
                        <CustomPaper className="flex w-full p-0">
                            <div className="w-full h-full flex flex-col">
                                <div className="flex gap-4 px-6 py-2 items-center">
                                    <img
                                        src={user.picture}
                                        alt="chatter"
                                        className="h-12 w-12 rounded-[100%] outline outline-primary outline-1"
                                    />
                                    <span className="text-lg">
                                        {user.firstName + ' ' + user.lastName}
                                    </span>
                                </div>
                                <Divider />
                                <div className="p-4">
                                    <Chat
                                        otherUserId={userId}
                                        thisUserId={me.id}
                                    />
                                </div>
                            </div>
                        </CustomPaper>
                    )}
                </>
            )}
        </StompSessionProvider>
    )
}

export default MessagesPage
