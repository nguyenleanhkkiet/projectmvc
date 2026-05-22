<html>
<body>
    <h1>Add Product</h1>
    <form action="add" method="post">
        <label for="name">Name:</label>
        <input type="text" id="name" name="name" required><br><br>

        <label for="price">Price:</label>
                <input type="number" id="price" name="price" step="0.01" required><br><br>

        <label for="description">Description:</label>
        <textarea id="description" name="description" required></textarea><br><br>

        <button type="submit">Add Product</button>
    </form>
</html>