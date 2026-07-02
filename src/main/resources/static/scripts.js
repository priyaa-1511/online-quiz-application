// Base API path for authentication and quiz requests
const API_BASE = '/api';

// Helper function to show status text on the current page
function showMessage(text) {
    const messageElement = document.getElementById('message');
    if (messageElement) {
        messageElement.textContent = text; // Set the text of the message element
    }
}

// Helper function to send a POST request with JSON data
async function postJson(url, data) {
    const response = await fetch(url, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(data) // Convert JavaScript object to JSON string
    });
    return response; // Return the response object for status handling
}

// Handles registration form submission
async function handleRegister(event) {
    event.preventDefault(); // Prevent default form refresh behavior
    const username = document.getElementById('username').value.trim();
    const password = document.getElementById('password').value.trim();
    const result = await postJson(`${API_BASE}/auth/register`, { username, password });
    const message = await result.text(); // Read the response body as plain text
    showMessage(message); // Display success or error message
    if (result.ok) {
        // If registration succeeds, navigate to login page after a short delay
        setTimeout(() => window.location.href = 'login.html', 1200);
    }
}

// Handles login form submission
async function handleLogin(event) {
    event.preventDefault(); // Prevent default form refresh behavior
    const username = document.getElementById('username').value.trim();
    const password = document.getElementById('password').value.trim();
    const result = await postJson(`${API_BASE}/auth/login`, { username, password });
    const message = await result.text(); // Read the response body as plain text
    showMessage(message); // Display success or error message
    if (result.ok) {
        // Navigate to quiz instruction page when login succeeds
        setTimeout(() => window.location.href = 'quiz_instructions.html', 900);
    }
}

// Loads quiz questions from backend and renders them on the page
async function loadQuizQuestions() {
    const response = await fetch(`${API_BASE}/quiz/questions`); // Request question data
    if (!response.ok) {
        showMessage('Unable to load quiz questions.');
        return;
    }
    const questions = await response.json(); // Parse JSON response into objects
    const container = document.getElementById('questions');
    if (!container) return;
    container.innerHTML = ''; // Clear any existing content from the quiz container
    questions.forEach((question, index) => {
        // Build each quiz question block with radio button options
        const card = document.createElement('div');
        card.className = 'question-card';
        const title = document.createElement('h2');
        title.textContent = `Question ${index + 1}`;
        const text = document.createElement('p');
        text.textContent = question.question;
        card.appendChild(title);
        card.appendChild(text);
        question.options.forEach((option, optionIndex) => {
            const label = document.createElement('label');
            label.className = 'question-option';
            const input = document.createElement('input');
            input.type = 'radio';
            input.name = `question-${index}`; // Group options under the same question name
            input.value = optionIndex; // Value is the option index
            label.appendChild(input);
            label.appendChild(document.createTextNode(` ${option}`));
            card.appendChild(label);
        });
        container.appendChild(card);
    });
}

// Collects selected answers and sends them to the backend to score the quiz
async function submitQuiz() {
    const questionCards = document.querySelectorAll('.question-card');
    const answers = [];
    questionCards.forEach((card, index) => {
        const selected = card.querySelector('input[name="question-' + index + '"]:checked');
        answers.push(selected ? Number(selected.value) : -1); // Use -1 for unanswered questions
    });
    const response = await postJson(`${API_BASE}/quiz/submit`, answers);
    if (!response.ok) {
        const errorText = await response.text();
        showMessage(errorText);
        return;
    }
    const result = await response.json();
    // Store the quiz result in session storage so result page can display it
    sessionStorage.setItem('quizResult', JSON.stringify(result));
    window.location.href = 'result.html'; // Redirect to the result page
}

// Displays the stored quiz result on the result page
function showResultPage() {
    const stored = sessionStorage.getItem('quizResult');
    const scoreText = document.getElementById('score-text');
    if (!scoreText) return;
    if (!stored) {
        scoreText.textContent = 'No quiz result available. Please take the quiz first.';
        return;
    }
    const result = JSON.parse(stored); // Convert stored JSON back into an object
    scoreText.textContent = `You scored ${result.score} out of ${result.total}.`;
}

// Register event listeners for pages that contain forms or quiz actions
function setupPage() {
    const registerForm = document.getElementById('register-form');
    if (registerForm) {
        registerForm.addEventListener('submit', handleRegister);
    }
    const loginForm = document.getElementById('login-form');
    if (loginForm) {
        loginForm.addEventListener('submit', handleLogin);
    }
    const submitButton = document.getElementById('submit-button');
    if (submitButton) {
        submitButton.addEventListener('click', submitQuiz);
    }
}

// Entry point when the script is loaded
window.addEventListener('DOMContentLoaded', () => {
    setupPage(); // Attach event listeners
    if (window.location.pathname.endsWith('quiz.html')) {
        loadQuizQuestions(); // Load questions when on quiz page
    }
    if (window.location.pathname.endsWith('result.html')) {
        showResultPage(); // Display result when on result page
    }
});
