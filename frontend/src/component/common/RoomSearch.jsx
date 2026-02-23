import React, { useState, useEffect } from 'react';
import DatePicker from 'react-datepicker';
import 'react-datepicker/dist/react-datepicker.css';
import ApiService from '../../service/ApiService';

const RoomSearch = ({ handleSearchResult }) => { //handleSearchResult is a callback function that'll be used to pass the search results to the parent component
    const [startDate, setStartDate] = useState(null);
    const [endDate, setEndDate] = useState(null);
    const [roomType, setRoomType] = useState('');
    const [roomTypes, setRoomTypes] = useState([]); //Stores the list of available room types
    const [error, setError] = useState('');

    /**This useEffect is going to be used to fetch the room types from the database */
    /**The empty array [] as the second argument ensures that this effect runs only once when the component mounts */
    //When component first renders, useEffect runs once
    useEffect(() => {
        const fetchRoomTypes = async () => {
            try {
                const types = await ApiService.getRoomTypes(); //fetch available room types from backend
                setRoomTypes(types);
            } catch (error) {
                console.error('Error fetching room types:', error.message);
            }
        };
        fetchRoomTypes();
    }, []);

    /**This methods is going to be used to show errors */
    const showError = (message, timeout = 5000) => {
        setError(message);
        setTimeout(() => {
            setError('');
        }, timeout);
    };

    /**THis is going to be used to fetch avaailabe rooms from database base on seach data that'll be passed in */
    const handleInternalSearch = async () => {
        if (!startDate || !endDate || !roomType) {
            showError('Please select all fields');
            return false;
        }
        try {
            // Convert startDate to the desired format
            const formattedStartDate = startDate ? startDate.toISOString().split('T')[0] : null; //toISOString(): provides both date and time. split('T')[0]: splits the date string at the 'T' character and returns the date part only. eg, "2026-02-16T03:26:55.000Z"
            const formattedEndDate = endDate ? endDate.toISOString().split('T')[0] : null;
            // Call the API to fetch available rooms
            const response = await ApiService.getAvailableRoomsByDateAndType(formattedStartDate, formattedEndDate, roomType);

            // Check if the response is successful
            if (response.statusCode === 200) {
                if (response.roomList.length === 0) {
                    showError('Room not currently available for this date range on the selected rom type.');
                    return
                }
                handleSearchResult(response.roomList); //the list is sent to the home page
                setError('');
            }
        } catch (error) {
            showError("Unown error occured: " + error.response.data.message);
        }
    };

    return (
        <section>
            <div className="search-container">
                <div className="search-field">
                    <label>Check-in Date</label>
                    <DatePicker
                        selected={startDate}
                        onChange={(date) => setStartDate(date)}
                        dateFormat="dd/MM/yyyy"
                        placeholderText="Select Check-in Date"
                    />
                </div>
                <div className="search-field">
                    <label>Check-out Date</label>
                    <DatePicker
                        selected={endDate}
                        onChange={(date) => setEndDate(date)}
                        dateFormat="dd/MM/yyyy"
                        placeholderText="Select Check-out Date"
                    />
                </div>

                <div className="search-field">
                    <label>Room Type</label>
                    <select value={roomType} onChange={(e) => setRoomType(e.target.value)}>
                        <option disabled value="">
                            Select Room Type
                        </option>
                        {roomTypes.map((roomType) => (
                            <option key={roomType} value={roomType}>
                                {roomType}
                            </option>
                        ))}
                    </select>
                </div>
                <button className="home-search-button" onClick={handleInternalSearch}>
                    Search Rooms
                </button>
            </div>
            {error && <p className="error-message">{error}</p>}
        </section>
    );
};

export default RoomSearch;