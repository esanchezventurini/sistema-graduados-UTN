import { PostDTO } from '../../models/post'
import AvatarEditor from 'react-avatar-editor'
import { getDate } from '../../helpers/utils'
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
                        height={40}
                        width={40}
                        border={0}
                        className="z-1 rounded-full pointer-events-none"
                    />
                </div>
                <div className="flex flex-col">
                    <span>{info.author.firstName + ' ' + info.author.lastName}</span>
                    <span className="text-xs">{getDate(info.dateCreated)}</span>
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
