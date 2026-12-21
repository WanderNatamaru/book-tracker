// Purpose: Save drafts when the form is not submitted; Reset when submitted.
// Only used when adding a new book

// Get the form
const form = document.getElementById("add-book-form");

// Get the input fields
const fields = ['title', 'author', 'language', 'format', 'seriesName',
                'volumeNumber', 'date', 'coverUrl', 'notes'];
const checkboxes = ['read', 'soiled'];

// SAVE: runs every time you type or change something
form.addEventListener('input', () => {
    fields.forEach(name => {
        sessionStorage.setItem(name, document.getElementById(name).value);
    });
    checkboxes.forEach(name => {
        sessionStorage.setItem(name, document.getElementById(name + '1').checked);
    });
});

// RESTORE: runs once when the page opens
fields.forEach(name => {
    const saved = sessionStorage.getItem(name);
    if (saved !== null) {
        document.getElementById(name).value = saved;
    }
});
checkboxes.forEach(name => {
    const saved = sessionStorage.getItem(name);
    if (saved !== null) {
        document.getElementById(name + '1').checked = (saved === 'true');
    }
});

// CLEAR: runs when you click "Save book"
form.addEventListener('submit', () => {
    sessionStorage.clear();
});