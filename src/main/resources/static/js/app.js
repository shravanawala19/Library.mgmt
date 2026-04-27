const API_BASE_URL = 'http://localhost:8080/api';

// Check if user is logged in
function checkAuth() {
    const user = localStorage.getItem('user');
    if (!user && !window.location.href.includes('login.html')) {
        window.location.href = 'login.html';
    }
}

// Logout
function logout() {
    localStorage.removeItem('user');
    window.location.href = 'login.html';
}

// Handle Login
async function handleLogin(e) {
    e.preventDefault();
    const username = document.getElementById('username').value;
    const password = document.getElementById('password').value;
    const errorMsg = document.getElementById('loginError');

    try {
        const response = await fetch(`${API_BASE_URL}/login`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ username, password })
        });

        if (response.ok) {
            const data = await response.json();
            localStorage.setItem('user', JSON.stringify(data.user));
            window.location.href = 'dashboard.html';
        } else {
            const data = await response.json();
            errorMsg.innerText = data.message || 'Invalid credentials';
        }
    } catch (error) {
        errorMsg.innerText = 'Server error. Please try again later.';
    }
}

// Handle Add Book
async function handleAddBook(e) {
    e.preventDefault();
    const title = document.getElementById('title').value;
    const author = document.getElementById('author').value;
    const available = document.getElementById('available').value;

    try {
        const response = await fetch(`${API_BASE_URL}/addBook`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ title, author, available })
        });

        if (response.ok) {
            alert('Book added successfully!');
            document.getElementById('addBookForm').reset();
        } else {
            alert('Failed to add book');
        }
    } catch (error) {
        alert('Server error');
    }
}

// Load all books
async function loadBooks() {
    try {
        const response = await fetch(`${API_BASE_URL}/books`);
        const books = await response.json();
        renderBooks(books);
    } catch (error) {
        console.error('Error fetching books:', error);
    }
}

// Search books
async function searchBooks() {
    const query = document.getElementById('searchInput').value;
    if (!query) {
        loadBooks();
        return;
    }
    try {
        const response = await fetch(`${API_BASE_URL}/books?search=${query}`);
        const books = await response.json();
        renderBooks(books);
    } catch (error) {
        console.error('Error searching books:', error);
    }
}

// Render books in table
function renderBooks(books) {
    const tbody = document.querySelector('#booksTable tbody');
    if (!tbody) return;
    
    tbody.innerHTML = '';
    books.forEach(book => {
        const tr = document.createElement('tr');
        tr.innerHTML = `
            <td>${book.bookId}</td>
            <td>${book.title}</td>
            <td>${book.author}</td>
            <td>${book.available}</td>
            <td class="actions">
                <button onclick="issueBook(${book.bookId})" class="btn btn-primary" ${book.available < 1 ? 'disabled' : ''}>Issue</button>
                <button onclick="deleteBook(${book.bookId})" class="btn btn-danger">Delete</button>
            </td>
        `;
        tbody.appendChild(tr);
    });
}

// Delete book
async function deleteBook(id) {
    if (!confirm('Are you sure you want to delete this book?')) return;
    
    try {
        const response = await fetch(`${API_BASE_URL}/deleteBook/${id}`, {
            method: 'DELETE'
        });
        
        if (response.ok) {
            alert('Book deleted successfully');
            loadBooks(); // reload table
        } else {
            alert('Failed to delete book');
        }
    } catch (error) {
        alert('Server error');
    }
}

// Issue Book
async function issueBook(bookId) {
    const userStr = localStorage.getItem('user');
    if (!userStr) return;
    const user = JSON.parse(userStr);
    
    try {
        const response = await fetch(`${API_BASE_URL}/issueBook`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ bookId: bookId, userId: user.userId })
        });
        
        if (response.ok) {
            alert('Book issued successfully!');
            loadBooks(); // refresh available count
        } else {
            const data = await response.json();
            alert(data.message || 'Failed to issue book');
        }
    } catch (error) {
        alert('Server error');
    }
}

// Load issued books (for dashboard)
async function loadIssuedBooks() {
    try {
        const response = await fetch(`${API_BASE_URL}/issuedBooks`);
        const issuedBooks = await response.json();
        const tbody = document.querySelector('#issuedBooksTable tbody');
        if (!tbody) return;
        
        tbody.innerHTML = '';
        issuedBooks.forEach(issue => {
            const tr = document.createElement('tr');
            tr.innerHTML = `
                <td>${issue.issueId}</td>
                <td>${issue.book.title}</td>
                <td>${issue.user.username}</td>
                <td>${issue.issueDate}</td>
                <td>${issue.returnDate ? issue.returnDate : 'Not Returned'}</td>
                <td>
                    ${!issue.returnDate ? `<button onclick="returnBook(${issue.issueId})" class="btn btn-success">Return</button>` : 'Returned'}
                </td>
            `;
            tbody.appendChild(tr);
        });
    } catch (error) {
        console.error('Error fetching issued books:', error);
    }
}

// Return book
async function returnBook(issueId) {
    try {
        const response = await fetch(`${API_BASE_URL}/returnBook`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ issueId: issueId })
        });
        
        if (response.ok) {
            alert('Book returned successfully!');
            loadIssuedBooks(); // refresh list
        } else {
            const data = await response.json();
            alert(data.message || 'Failed to return book');
        }
    } catch (error) {
        alert('Server error');
    }
}
