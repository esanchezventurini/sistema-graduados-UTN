import { useEffect, useState } from 'react'
import { useParams } from 'react-router-dom'
import PostService from '../../services/PostService'
import { PostDTO } from '../../models/post'
import Post from '../home/Post'
import CustomPaper from '../../containers/Paper'
import { CircularProgress } from '@mui/material'

const SinglePostPage = () => {
    const { postId } = useParams<{ postId: string }>()
    const [post, setPost] = useState<PostDTO>()
    const [mutate, setMutate] = useState<boolean>(false)

    useEffect(() => {
        if (!postId) return
        new PostService().getPostById(postId).then((response) => {
            if (response.status === 200) setPost(response.data)
        })
    }, [postId, mutate])

    return (
        <>
            {post ? (
                <CustomPaper>
                    <Post
                        single
                        info={post}
                        setMutate={setMutate}
                    />
                </CustomPaper>
            ) : (
                <CircularProgress
                    className="m-5 text-primary"
                    size={64}
                />
            )}
        </>
    )
}

export default SinglePostPage
