import React from 'react';

const Pagination = ({ roomsPerPage, totalRooms, currentPage, paginate }) => {
    const pageNumbers = [];

    for (let i = 1; i <= Math.ceil(totalRooms / roomsPerPage); i++) { //Math.ceil(): Rounds UP to the nearest whole number. Calculate how many pages are needed and create an array of page numbers.
        pageNumbers.push(i);
    }

    return (
        <div className='pagination-nav'>
            <ul className="pagination-ul">
                {pageNumbers.map((number) => ( //Creates a button for each page number in the array.
                    <li key={number} className="pagination-li">
                        <button onClick={() => paginate(number)} className={`pagination-button ${currentPage === number ? 'current-page' : ''}`}>
                            {number}
                        </button>
                    </li>
                ))}
            </ul>
        </div>
    );
};

export default Pagination;