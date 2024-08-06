import { useParams } from 'react-router-dom'
import CustomPaper from '../../containers/Paper'
import UserBasicInfo from './UserBasicInfo'
import { useEffect, useState } from 'react'
import { UserDTO } from '../../models/users'
import UserService from '../../services/UserService'
import RegisterProvider from '../../context/RegisterContext'
import {
    UserEducationalExperienceCard,
    UserProfessionalExperienceCard,
} from './UserExperienceCards'
import { sortDates } from '../../helpers/utils'

const UserPage = () => {
    const { userId } = useParams<{ userId: string }>()
    const [user, setUser] = useState<UserDTO>()
    const [self, setSelf] = useState<boolean>(false)

    useEffect(() => {
        const userService = new UserService()
        userService.getUserById(userId!).then((response) => {
            if (response.status !== 200) return
            setUser(response.data)
        })
        userService.getCurrentUser().then((response) => {
            if (response.status !== 200) return
            setSelf((response.data as UserDTO).id === userId)
        })
    }, [userId])

    return (
        <RegisterProvider>
            <div className="w-full">
                {user && (
                    <div className="flex flex-col gap-4 w-full text-primary">
                        <UserBasicInfo
                            user={user}
                            self={self}
                        />
                        <CustomPaper>
                            <span className="text-2xl font-semibold">Experiencia laboral</span>
                            <div className="flex flex-col gap-5 mt-2">
                                {user.workHistories
                                    .sort((x, y) => sortDates(x.endDate, y.endDate))
                                    .map((info) => (
                                        <UserProfessionalExperienceCard
                                            info={info}
                                            key={`work${info.startDate}`}
                                        />
                                    ))}
                            </div>
                        </CustomPaper>
                        <CustomPaper>
                            <span className="text-2xl font-semibold">Educación</span>
                            <div className="flex flex-col gap-5 mt-2">
                                {user.educationalHistories
                                    .sort((x, y) => sortDates(x.endDate, y.endDate))
                                    .map((info) => (
                                        <UserEducationalExperienceCard
                                            info={info}
                                            key={`education${info.startDate}`}
                                        />
                                    ))}
                            </div>
                        </CustomPaper>
                        <CustomPaper>Publicaciones</CustomPaper>
                    </div>
                )}
            </div>
        </RegisterProvider>
    )
}

export default UserPage
