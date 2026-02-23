import React, { useState } from "react";
import { useNavigate, useLocation } from "react-router-dom";
import ApiService from "../../service/ApiService";

// useLocation: Hook that returns the current location object, containing information about the current URL and state passed during navigation

function LoginPage() {
    const [email, setEmail] = useState('');
    const [password, setPassword] = useState('');
    const [error, setError] = useState('');
    const navigate = useNavigate();
    const location = useLocation(); // Contains information about where the user came from before landing on the login page

    const from = location.state?.from?.pathname || '/home';
    /*  location.state: Data passed when navigating to this page
        from: Object containing the previous location
        pathname: The URL path the user was trying to access */

    // Allows redirecting users back to where they were before being sent to login. (e.g., if they tried to access a protected page)

    const handleSubmit = async (e) => {  // e: The event object automatically passed when form is submitted
        e.preventDefault(); //prevents defult for submission and page reloading

        if (!email || !password) {
            setError('Please fill in all fields.');
            setTimeout(() => setError(''), 5000); //Auto-hides the error message after 5 seconds
            return;
        }

        try {
            const response = await ApiService.loginUser({ email, password });
            if (response.statusCode === 200) {
                localStorage.setItem('token', response.token); //survives page refreshes
                localStorage.setItem('role', response.role); //stores the role of the user (admin, user, etc.)
                navigate(from, { replace: true }); //replace: true ensures the login page isn't added to the browser history, preventing users from navigating back to it after logging in, once the back button is pressed, The user cannot use the browser's back button to return to the current page
                // Navigates to the location stored in from variable
            }
        } catch (error) {
            setError(error.response?.data?.message || error.message);
            //Without ?., this code would crash if error.response or error.response.data is undefined
            setTimeout(() => setError(''), 5000);
        }
    };

    return (
        <div className="auth-container">
            <h2>Login</h2>
            {error && <p className="error-message">{error}</p>} {/* Conditional rendering: Only shows if error has a value. error &&: If error is truthy (not empty), render the following JSX */}
            <form onSubmit={handleSubmit}>
                <div className="form-group">
                    <label>Email: </label>
                    <input
                        type="email"
                        value={email}
                        onChange={(e) => setEmail(e.target.value)}
                        required
                    />
                </div>
                <div className="form-group">
                    <label>Password: </label>
                    <input
                        type="password"
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                        required
                    />
                </div>
                <button type="submit">Login</button>
            </form>

            <p className="register-link">
                Don't have an account? <a href="/register">Register</a>
            </p>
        </div>
    );
}

export default LoginPage;