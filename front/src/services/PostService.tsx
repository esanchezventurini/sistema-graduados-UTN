import { NewPost } from '../app/home/HomePage'
import fetchApi from './fetchApi'

const baseUrl = `${process.env.REACT_APP_API_URL}/api/posts`

class PostService {
    createPost = async (post: NewPost) => {
        return fetchApi(`${baseUrl}`, {
            method: 'POST',
            body: JSON.stringify(post),
        })
    }

    getPublishedPosts = async () => {
        return fetchApi(`${baseUrl}/published`, {
            method: 'GET',
        })
    }
}

export default PostService
