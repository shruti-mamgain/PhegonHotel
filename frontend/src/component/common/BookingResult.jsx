import React from 'react';
import { Link } from 'react-router-dom';

const BookingResult = ({ bookingSearchResults }) => { //bookingSearchResults: Array of booking objects passed from parent component 
    return (
        <div className="booking-results">
            {bookingSearchResults.map((booking) => (
                <div key={booking.id} className="booking-result-item">
                    <p>Room ID: {booking.roomId}</p>
                    <p>User ID: {booking.userId}</p>
                    <p>Start Date: {booking.startDate}</p>
                    <p>End Date: {booking.endDate}</p>
                    <p>Status: {booking.status}</p>
                    <Link to={`/admin/edit-booking/${booking.id}`} className="edit-link">Edit</Link> {/*Creates a clickable link that navigates to the booking edit page.*/}
                    {/*<Link>: Client-side navigation (fast, no page reload)*/}
                </div>
            ))}
        </div>
    );
};

export default BookingResult;