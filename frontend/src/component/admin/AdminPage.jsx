import React, { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom"; /*Used t navigate throught different webpages within the application */
import ApiService from '../../service/ApiService'; //service module that handles API calls to your backend 
const AdminPage = () => {
    const [adminName, setAdminName] = useState('');
    const navigate = useNavigate();

    useEffect(() => {  //arrow function inside will execute after the component renders
        const fetchAdminName = async () => { //async: Indicates this function will use promises and await keywords
            try {
                const response = await ApiService.getUserProfile();
                setAdminName(response.user.name);
            } catch (error) {
                console.error('Error fetching admin details:', error.message);
            }
        };

        fetchAdminName(); //calls the function to fetch the admin name
    }, []); //empty array: ensures the effect runs only once when the component mounts

    return (
        <div className="admin-page">
            <h1 className="welcome-message">Welcome, {adminName}</h1>
            <div className="admin-actions">
                <button className="admin-button" onClick={() => navigate('/admin/manage-rooms')}>
                    Manage Rooms
                </button>
                <button className="admin-button" onClick={() => navigate('/admin/manage-bookings')}>
                    Manage Bookings
                </button>
            </div>
        </div>
    );
}

export default AdminPage;