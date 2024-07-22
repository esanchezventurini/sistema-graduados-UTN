import { CameraAltOutlined, ImageOutlined } from '@mui/icons-material'
import { CircularProgress, Slider } from '@mui/material'
import Grid from '@mui/material/Unstable_Grid2/Grid2'
import { useRef, useState } from 'react'
import AvatarEditor from 'react-avatar-editor'

import styles from './imageUploader.module.css'
import CustomButton from '../../../components/Button'

interface FormProps {
    setIsOpen: (arg0: boolean) => void
    setAvatarImage: (arg0: string | undefined) => void
    userId?: string
}

export function AvatarPlaceholder() {
    return (
        <div className="flex h-full w-full items-center justify-center bg-light-bg">
            <CameraAltOutlined
                className="transition-all duration-200 group-hover:text-gray"
                fontSize="large"
            />
        </div>
    )
}

function ImageUploader({ setIsOpen, setAvatarImage, userId }: FormProps) {
    const [zoom, setZoom] = useState<number>(10)
    const [image, setImage] = useState<File | null>(null)
    const fileRef = useRef<HTMLInputElement>(null)
    const editorRef = useRef<AvatarEditor>(null)
    const [loading, setLoading] = useState<boolean>(false)
    const [error, setError] = useState<string>('')

    const saveHandler = async () => {
        if (editorRef.current) {
            setLoading(true)
            const originalImage = editorRef.current.getImage()

            setAvatarImage(
                originalImage.toDataURL('image/png').replace('image/png', 'image/octet-stream'),
            )

            setLoading(false)
            setIsOpen(false)
        }
    }

    return (
        <div className="w-[80vw] px-4 pt-1 lg:w-full">
            <div className="order-none mb-8 flex-none flex-grow-0 text-xl font-medium text-secondary sm:text-2xl">
                Cambio de imagen de perfil
            </div>

            <Grid container>
                <Grid
                    md={3}
                    sm={4}
                    xs={12}
                >
                    <div className="relative mx-[auto] mb-5 h-36 w-36 overflow-hidden rounded-full outline outline-secondary md:mx-[inherit]">
                        {image ? (
                            <div className={styles.canvas}>
                                <AvatarEditor
                                    ref={editorRef}
                                    disableBoundaryChecks
                                    border={5}
                                    borderRadius={0}
                                    height={1000}
                                    image={image}
                                    rotate={0}
                                    scale={zoom / 10 + 0.3}
                                    style={{
                                        height: 150,
                                        width: 142,
                                        zIndex: 1,
                                        position: 'absolute',
                                    }}
                                    width={1000}
                                />
                                <img
                                    alt="Avatar Placeholder"
                                    className="relative left-0 top-[-14px] z-[999] h-[150px] w-[145px] opacity-70"
                                    src="/silueta.svg"
                                />
                            </div>
                        ) : (
                            <AvatarPlaceholder />
                        )}
                    </div>
                </Grid>

                <Grid
                    md={9}
                    sm={8}
                    xs={12}
                >
                    <CustomButton
                        className="bg-light-bg text-secondary mx-[auto] sm:mx-[inherit] flex sm:inline-flex"
                        startIcon={<ImageOutlined />}
                        text="Cargar imagen"
                        onClick={() => {
                            fileRef.current?.click()
                        }}
                    />
                    {error ? <div className="mt-2">{error}</div> : null}
                    <input
                        ref={fileRef}
                        accept="image/*"
                        className="inset-x-0 inset-y-0 overflow-hidden whitespace-nowrap"
                        style={{
                            clip: 'rect(0 0 0 0)',
                            clipPath: 'inset(50%)',
                            height: 1,
                            width: 1,
                        }}
                        type="file"
                        onChange={(e: React.ChangeEvent<HTMLInputElement>) => {
                            if (e.target.files && e.target.files[0]) {
                                if (Math.round(e.target.files[0].size / 1024) > 512) {
                                    setError('El tamaño del archivo no puede exceder los 500kb')

                                    return
                                }
                                setError('')
                                setImage(e.target.files[0])
                            }
                        }}
                    />
                    {image ? (
                        <>
                            <div className="mt-2 pl-3 text-xs">Acercamiento</div>

                            <Slider
                                className="text-light-bg"
                                marks={false}
                                min={1}
                                max={100}
                                step={1}
                                value={zoom}
                                onChange={(event: Event, zoom: number | number[]) => {
                                    if (typeof zoom === 'number') {
                                        setZoom(zoom)
                                    }
                                }}
                            />
                        </>
                    ) : null}
                </Grid>

                <Grid xs={12}>
                    <div className="text-md font-medium text-secondary">
                        Puedes arrastrar la imagen y acercarla para lograr un buen encuadre
                    </div>
                </Grid>
            </Grid>

            <Grid
                container
                display="flex"
                justifyContent="flex-end"
                mt={2}
                spacing={2}
            >
                <Grid
                    md={3}
                    mt={2}
                    xs={6}
                >
                    <CustomButton
                        className="bg-light-bg text-secondary w-full"
                        text="Cerrar"
                        onClick={() => setIsOpen(false)}
                    />
                </Grid>
                <Grid
                    md={3}
                    mt={2}
                    xs={6}
                >
                    <CustomButton
                        className="bg-secondary text-white w-full"
                        disabled={!image || loading}
                        startIcon={loading ? <CircularProgress size={16} /> : null}
                        text="Guardar"
                        onClick={saveHandler}
                    />
                </Grid>
            </Grid>
        </div>
    )
}

export default ImageUploader
