import { Post } from '../app/home/HomePage'
import fetchApi from './fetchApi'

const baseUrl = `${process.env.REACT_APP_API_URL}/api/posts`

class PostService {
    createPost = async (post: Post) => {
        return fetchApi(`${baseUrl}`, {
            method: 'POST',
            body: JSON.stringify(post),
        })
    }
}

export default PostService
