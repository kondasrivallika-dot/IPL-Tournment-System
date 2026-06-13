/* ============================================================
   IPL Tournament Management System — Client-side Validation
   ============================================================ */

/**
 * Validates the login form.
 * Returns false to prevent submission if validation fails.
 */
function validateLogin() {
    const username = document.querySelector('[name="username"]').value.trim();
    const password = document.querySelector('[name="password"]').value.trim();

    if (!username) {
        showError('Username is required.');
        return false;
    }
    if (!password) {
        showError('Password is required.');
        return false;
    }
    return true;
}

/**
 * Validates the Add Team form.
 */
function validateTeam() {
    const name = document.querySelector('[name="name"]').value.trim();
    if (!name) {
        showError('Team name is required.');
        return false;
    }
    return true;
}

/**
 * Validates the Add Player form.
 */
function validatePlayer() {
    const name   = document.querySelector('[name="name"]').value.trim();
    const teamId = document.querySelector('[name="teamId"]').value;

    if (!name) {
        showError('Player name is required.');
        return false;
    }
    if (!teamId || teamId === '0') {
        showError('Please select a team.');
        return false;
    }
    return true;
}

/**
 * Validates the Add Match form.
 */
function validateMatch() {
    const team1  = document.querySelector('[name="team1"]').value.trim();
    const team2  = document.querySelector('[name="team2"]').value.trim();
    const winner = document.querySelector('[name="winner"]').value.trim();

    if (!team1 || !team2) {
        showError('Both teams are required.');
        return false;
    }
    if (team1 === team2) {
        showError('Team 1 and Team 2 cannot be the same.');
        return false;
    }
    if (!winner) {
        showError('Winner is required.');
        return false;
    }
    if (winner !== team1 && winner !== team2 && winner !== 'No Result') {
        showError('Winner must be one of the playing teams or "No Result".');
        return false;
    }
    return true;
}

/**
 * Displays an error message inside a div#error-box (if present),
 * otherwise falls back to a browser alert.
 */
function showError(msg) {
    const box = document.getElementById('error-box');
    if (box) {
        box.textContent = msg;
        box.style.display = 'block';
    } else {
        alert(msg);
    }
}

/**
 * Prompts the user before a destructive (delete) action.
 * Use: <a href="..." onclick="return confirmDelete()">Delete</a>
 */
function confirmDelete() {
    return confirm('Are you sure you want to delete this record? This action cannot be undone.');
}
