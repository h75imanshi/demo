// js/app.js

const API_BASE_URL = 'http://localhost:8080/api/v1/status'; // URL for the Spring Boot Controller

document.addEventListener('DOMContentLoaded', () => {
    // Event listener for the 'Application Status' link shown in the video
    const statusLink = document.getElementById('status-link');
    if (statusLink) {
        statusLink.addEventListener('click', fetchApplicationStatuses);
    }
});

/**
 * Function to fetch application data from the Spring Boot backend API.
 * This simulates the user clicking the 'Application Status' link.
 */
function fetchApplicationStatuses(event) {
    event.preventDefault(); // Stop link from navigating

    const appListElement = document.getElementById('application-list');
    appListElement.innerHTML = 'Fetching data...';

    // 1. Make an asynchronous GET request to the Spring Boot endpoint
    fetch(API_BASE_URL + '/user/applications')
        .then(response => {
            // Check if the HTTP status is successful (200-299)
            if (!response.ok) {
                throw new Error(`HTTP error! status: ${response.status}`);
            }
            // 2. Parse the JSON response body
            return response.json();
        })
        .then(data => {
            // 3. Update the HTML with the received data
            renderApplicationList(data);
        })
        .catch(error => {
            console.error('Error fetching applications:', error);
            appListElement.innerHTML = `<div class="alert alert-danger">Error loading status: ${error.message}. Is the Spring Boot backend running?</div>`;
        });
}

/**
 * Renders the fetched list of applications into the dashboard.
 * @param {Array<Object>} applications - List of application objects from the API.
 */
function renderApplicationList(applications) {
    const appListElement = document.getElementById('application-list');
    if (applications.length === 0) {
        appListElement.innerHTML = '<p>No pending applications found.</p>';
        return;
    }

    appListElement.innerHTML = applications.map(app => `
        <div class="list-group-item d-flex justify-content-between align-items-center">
            <strong>ID: ${app.id}</strong> - ${app.titleName}
            <span class="badge badge-info">${app.status}</span>
        </div>
    `).join('');
}