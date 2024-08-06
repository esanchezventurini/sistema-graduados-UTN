import { dateFormatter } from '../../helpers/utils'
import { UserEducationalHistoryDTO, UserWorkHistoryDTO } from '../../models/users'

const getEndDate = (endDate: Date) => {
    return endDate ? dateFormatter(new Date(endDate)) : 'Actualidad'
}

interface ProfessionalProps {
    info: UserWorkHistoryDTO
}
export const UserProfessionalExperienceCard = ({ info }: ProfessionalProps) => {
    return (
        <div className="flex gap-4 items-center h-24">
            <div className="bg-success w-[5px] h-full" />
            <div className="flex mt-3 gap-20 w-full h-full">
                <div className="flex flex-col h-full w-[25%]">
                    <span className="text-lg mb-3">{`${info.jobTitle} - ${info.employerName}`}</span>
                    <span>
                        {`${dateFormatter(new Date(info.startDate))} - ${getEndDate(info.endDate)}`}
                    </span>
                    <span>{info.employerCountry}</span>
                </div>
                <div className="flex flex-col overflow-auto h-20 w-[70%]">
                    <span className="text-lg mb-3">Responsabilidades:</span>
                    <span>{info.description}</span>
                </div>
            </div>
        </div>
    )
}

interface EducationalProps {
    info: UserEducationalHistoryDTO
}
export const UserEducationalExperienceCard = ({ info }: EducationalProps) => {
    return (
        <div className="flex gap-4 items-center h-24">
            <div className="bg-alert w-[5px] h-full" />
            <div className="flex mt-3 gap-20 w-full h-full">
                <div className="flex flex-col h-full w-[25%]">
                    <span className="text-lg mb-3">{info.areaOfStudy}</span>
                    <span>
                        {`${dateFormatter(new Date(info.startDate))} - ${getEndDate(info.endDate)}`}
                    </span>
                    <span>{info.degree}</span>
                </div>
                <div className="flex flex-col h-20 w-[70%]">
                    <span className="text-lg mb-3">{info.school}</span>
                    <span>{info.country}</span>
                </div>
            </div>
        </div>
    )
}
