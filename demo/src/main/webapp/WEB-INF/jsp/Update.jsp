<html>
<head>
    <title>Update Book</title>
    <style>
        body { font-family: sans-serif; background-color: #f4f4f4; display: flex; justify-content: center; padding-top: 50px; }
        .form-card { background: white; padding: 30px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); width: 400px; }
        input { width: 100%; padding: 10px; margin: 10px 0; border: 1px solid #ccc; border-radius: 5px; }
        .update-btn { width: 100%; padding: 10px; background: #ffc107; color: black; border: none; border-radius: 5px; cursor: pointer; }
    </style>
</head>
<body>
    <div class="form-card">
        <h3>Update Book Details</h3>
        <form action="/save" method="post">
            <!-- Hidden ID so the database knows which one to update -->
            <input type="hidden" name="id" value="${book.id}">
            
            <label>Book Title:</label>
            <input type="text" name="title" value="${book.title}" required>
            
            <label>Genre:</label>
            <input type="text" name="genre" value="${book.genre}" required>
            
            <label>Author Name:</label>
            <input type="text" name="author.name" value="${book.author.name}" required>
            
            <button type="submit" class="update-btn">Confirm Changes</button>
        </form>
        <br>
        <a href="/">Cancel</a>
    </div>
</body>
</html>