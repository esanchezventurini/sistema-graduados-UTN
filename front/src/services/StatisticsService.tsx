import dayjs from 'dayjs'
import { ApiRoutes } from '../helpers/routes'
import fetchApi from './fetchApi'
import { formatDateStringToLocalDate } from '../helpers/utils'

const baseUrl = `${process.env.REACT_APP_API_URL}/api/statistics`

const getStatisticsFilters = (career?: string, startYear?: string, endYear?: string) => {
    return new URLSearchParams({
        ...(!!career ? { career: career } : {}),
        ...(!!startYear
            ? { startYear: dayjs(formatDateStringToLocalDate(startYear)).format('YYYY') }
            : {}),
        ...(!!endYear
            ? { endYear: dayjs(formatDateStringToLocalDate(endYear)).format('YYYY') }
            : {}),
    }).toString()
}

class StatisticsService {
    getHierarchicalPositions = async (carreer?: string, startDate?: string, endDate?: string) => {
        return fetchApi(
            `${baseUrl}${ApiRoutes.statistics.hierarchicalPositions}?${getStatisticsFilters(carreer, startDate, endDate)}`,
            {
                method: 'GET',
            },
        )
    }

    getDaysToReachHierarchicalPosition = async (
        position: string,
        carreer?: string,
        startDate?: string,
        endDate?: string,
    ) => {
        const positionParam = new URLSearchParams({ hierarchicalPosition: position }).toString()
        return fetchApi(
            `${baseUrl}${ApiRoutes.statistics.daysToReachHierarchicalPosition}?${getStatisticsFilters(carreer, startDate, endDate)}&${positionParam}`,
            {
                method: 'GET',
            },
        )
    }

    getCommonsRoles = async (
        carreer?: string,
        startDate?: string,
        endDate?: string,
        roleNumbers?: string,
    ) => {
        const amountParam = new URLSearchParams({ amount: roleNumbers ?? '' })
        return fetchApi(
            `${baseUrl}${ApiRoutes.statistics.commonsRoles}?${getStatisticsFilters(carreer, startDate, endDate)}${roleNumbers && '&' + amountParam}`,
            {
                method: 'GET',
            },
        )
    }
}

export default StatisticsService
