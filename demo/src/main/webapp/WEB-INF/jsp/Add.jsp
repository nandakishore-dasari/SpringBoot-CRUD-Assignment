<html>
<head>
    <title>Add Book</title>
    <style>
        body { font-family: sans-serif; background-color: #f4f4f4; display: flex; justify-content: center; padding-top: 50px; }
        .form-card { background: white; padding: 30px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); width: 400px; }
        input { width: 100%; padding: 10px; margin: 10px 0; border: 1px solid #ccc; border-radius: 5px; }
        button { width: 100%; padding: 10px; background: #007bff; color: white; border: none; border-radius: 5px; cursor: pointer; }
        button:hover { background: #0056b3; }
    </style>
</head>
<body>
    <div class="form-card">
        <h3>Add New Book</h3>
        <form action="/save" method="post">
            <label>Book Title:</label>
            <input type="text" name="title" required>
            
            <label>Genre:</label>
            <input type="text" name="genre" required>
            
            <label>Author Name:</label>
            <input type="text" name="author.name" required>
            
            <button type="submit">Save to Database</button>
        </form>
        <br>
        <a href="/">Back to List</a>
    </div>
</body>
</html>