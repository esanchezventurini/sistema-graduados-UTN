import React from 'react';
import linkedinLogo from '../../../res/LinkedInLogo/default.png';
import UserService from '../../Services/UserService';

const userService = new UserService();

const LINKEDIN_CLIENT_SECRET = '';
const LINKEDIN_CLIENT_ID = '';
const LINKEDIN_CALLBACK_URL = 'http://localhost:3000/login';
const linkedinOAuthURL = `https://www.linkedin.com/oauth/v2/authorization?response_type=code&client_id=${LINKEDIN_CLIENT_ID}&redirect_uri=${encodeURIComponent(
  LINKEDIN_CALLBACK_URL
)}&scope=openid profile`;

const LinkedInOAuth = () => {
  const handleLogin = async (code: any) => {
    const response = await userService.linkedInUsers(code);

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