/** @type {import('tailwindcss').Config} */
module.exports = {
    content: ['./src/**/*.{js,jsx,ts,tsx}'],
    corePlugins: {
        preflight: false,
    },
    theme: {
        extend: {
            boxShadow: {
                default: '6px 3px 20px 0 rgba(51, 55, 82, 0.3)',
                secondary: '1px 0px 16px 0px rgba(31, 34, 50, 0.25)',
            },
            dropShadow: {
                default: '1px 0px 16px 0 rgba(31, 34, 50, 0.15)',
            },
            borderRadius: {
                default: '20px',
            },
            colors: {
                primary: '#434a73',
                secondary: '#333752',
                dark: '#1F2232',
                light: '#f5f6fa',
                success: '#2D9A29',
                error: '#D32F2F',
                alert: '#E06C00',
                optional: '#CEDBED',
                gray: '#757D8A',
                caution: '#F57C00',
                disabled: '#e0e0e0',
                linkedin: '#0A66C2',
                hoverLinkedin: '#085a9c',
            },
            screens: {
                xs: '480px',
                sm: '640px',
                md: '768px',
            },
        },
    },
    plugins: [require('tailwindcss-unimportant')({ important: '#root' })],
    important: true,
}
