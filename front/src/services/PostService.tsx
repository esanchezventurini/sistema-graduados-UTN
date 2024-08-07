import { SimplePostDTO } from '../models/post'
import fetchApi from './fetchApi'

const baseUrl = `${process.env.REACT_APP_API_URL}/api/posts`

class PostService {
    createPost = async (post: SimplePostDTO) => {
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

    editPost = async (postId: string, post: SimplePostDTO) => {
        return fetchApi(`${baseUrl}/${postId}`, {
            method: 'PUT',
            body: JSON.stringify(post),
        })
    }

    deletePost = async (postId: string) => {
        return fetchApi(`${baseUrl}/${postId}`, {
            method: 'DELETE',
        })
    }

    likePost = async (postId: string) => {
        return fetchApi(`${baseUrl}/${postId}/likes`, {
            method: 'POST',
        })
    }

    dislikePost = async (postId: string) => {
        return fetchApi(`${baseUrl}/${postId}/likes`, {
            method: 'DELETE',
        })
    }
}

export default PostService
