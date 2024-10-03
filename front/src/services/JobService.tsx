import { ApiRoutes } from '../helpers/routes'
import { RequestEditJobPostDTO, RequestJobPostDTO, SimpleJobPostDTO } from '../models/post'
import fetchApi from './fetchApi'

const baseUrl = `${process.env.REACT_APP_API_URL}/api/jobPosts`

class JobService {
    getJobPosts = async () => {
        return fetchApi(`${baseUrl}${ApiRoutes.jobPosts.getAll}`, {
            method: 'GET',
        })
    }

    getMyJobPosts = async () => {
        return fetchApi(`${baseUrl}${ApiRoutes.jobPosts.me}`, {
            method: 'GET',
        })
    }

    createJobPost = async (post: SimpleJobPostDTO) => {
        return fetchApi(`${baseUrl}${ApiRoutes.jobPosts.create}`, {
            method: 'POST',
            body: JSON.stringify(new RequestJobPostDTO(post)),
        })
    }

    editJobPost = async (postId: string, post: SimpleJobPostDTO) => {
        return fetchApi(`${baseUrl}/${postId}`, {
            method: 'PUT',
            body: JSON.stringify(new RequestEditJobPostDTO(post)),
        })
    }

    deleteJobPost = async (postId: string) => {
        return fetchApi(`${baseUrl}/${postId}`, {
            method: 'DELETE',
        })
    }

    postulateJob = async (postId: string, files: { profile: any; cv: any }, salary: string) => {
        const formData = new FormData()

        formData.append('resume', files.profile)
        formData.append('resume', files.cv)

        formData.append('pretendedSalary', salary)

        return fetchApi(
            `${baseUrl}/${postId}${ApiRoutes.jobPosts.candidates}?pretendedSalary=${salary}&resume=${files}`,
            {
                method: 'POST',
            },
        )
    }
}

export default JobService
