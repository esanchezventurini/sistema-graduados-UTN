import React from 'react'
import { PostDTO } from '../../models/post'
import styles from '../register/avatarUploader/avatarUploader.module.css'
import AvatarEditor from 'react-avatar-editor'
import { dateFormatter } from '../../helpers/utils'
import ThumbUpAltIcon from '@mui/icons-material/ThumbUpAlt'
import CommentIcon from '@mui/icons-material/Comment'
import { IconButton } from '@mui/material'

interface Props {
    info: PostDTO
}

const Post = ({ info }: Props) => {
    return (
        <div className="flex flex-col gap-4">
            <div className="flex gap-4 items-center">
                <div>
                    <AvatarEditor
                        image={info.author.picture}
                        disableBoundaryChecks
                        borderRadius={0}
                        height={40}
                        width={40}
                        border={5}
                        rotate={0}
                        scale={5}
                        className="z-1 rounded-full"
                    />
                </div>
                <div className="flex flex-col">
                    <span>{info.author.firstName + ' ' + info.author.lastName}</span>
                    <span className="text-xs">{'02/03/12'}</span>
                </div>
            </div>
            <span>{info.title}</span>
            <img
                alt="Post"
                src={info.image}
            />
            <span>{info.content}</span>
            <div>
                <IconButton>
                    <ThumbUpAltIcon />
                </IconButton>
                <IconButton>
                    <CommentIcon />
                </IconButton>
            </div>
        </div>
    )
}

export default Post
