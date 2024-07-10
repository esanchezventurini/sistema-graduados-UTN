import React from 'react';
import linkedinLogo from '../../../res/LinkedInLogo/default.png';

const LINKEDIN_CLIENT_SECRET = '';
const LINKEDIN_CLIENT_ID = '';
const LINKEDIN_CALLBACK_URL = 'http://localhost:3000/login';
const linkedinOAuthURL = `https://www.linkedin.com/oauth/v2/authorization?response_type=code&client_id=${LINKEDIN_CLIENT_ID}&redirect_uri=${encodeURIComponent(
  LINKEDIN_CALLBACK_URL
)}&scope=openid profile`;

const LinkedInOAuth = () => {
  const handleLogin = async (code: any) => {


    // Llamar al backend, pasarle el code y que el backend haga el fetch a LinkedIn
    const data = await fetch('https://www.linkedin.com/oauth/v2/accessToken', {
      method: 'POST',
      body: new URLSearchParams({
        grant_type: 'authorization_code',
        code,
        redirect_uri: LINKEDIN_CALLBACK_URL,
        client_id: LINKEDIN_CLIENT_ID,
        client_secret: LINKEDIN_CLIENT_SECRET
      })
    }).then((response) => response.json());
    const accessToken = data.access_token;

    // Fetch the user's LinkedIn profile
    const userProfile = await fetch(
      'https://api.linkedin.com/v2/me?projection=(id,firstName,lastName)',
      {
        headers: {
          Authorization: `Bearer ${accessToken}`
        }
      }
    );
  };

  const handleLinkedInCallback = () => {
    const queryString = window.location.search;
    const urlParams = new URLSearchParams(queryString);
    const code = urlParams.get('code');
    if (code) handleLogin(code);
  };

  React.useEffect(() => {
    handleLinkedInCallback();
  }, []);

  return (
    <div>
      <a href={linkedinOAuthURL}>
        <img src={linkedinLogo} alt="Sign in with LinkedIn" />
      </a>
    </div>
  );
};

export default LinkedInOAuth;