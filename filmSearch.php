<!DOCTYPE html>
<html>

<!-- php database call -->
<?php
$server = ""; // fill this in when in lab computers
$username = "khanta01_web";
$password = "";
$dbname = "f25_khanta01";
?>

<head>
<title>
Search your film.
</title>
</head>

<body>
<?php

    $conn = mysqli_connect($server, $username, $password);
    if($conn ->error){
        die("Connection Failed: " . $conn->error);
    }

?>

<h1>Search your film here!</h1>
<h2>Enter at least two attributes.</h2>
<form action ="" method ="POST">
<label style="display:inline-block; width:50px;">Title:</label>
<input type = "text" name = "Title" placeholder = "Title here" style="width:150px">
<br><br>

<label style="display:inline-block; width:50px;">Rating:</label>
<input type = "text" name = "Rating" placeholder = "Rating here" style="width:150px">
<br><br>

<label style="display:inline-block; width:50px;">Length:</label>
<input type = "text" name = "Length" placeholder = "Length here" style="width:150px">

<!-- Submit form and place values into var -->
 <br><br>
 <input type = "submit" value = "Send">

<?php
$val = 0;
$title = $_POST["Title"];
$rating = $_POST["Rating"];
$length = $_POST["Length"];

if($title !== '')$val++;
if($rating !== '')$val++;
if($length !== '')$val++;

if($val < 2){
    echo "<p>Please fill in at least two search fields.</p>";
} else{
    
}




?>

</form>



</body>
</html>

<?php
/*
Create a php page called filmSearch.php
 which allows the user to search for a 
 film using at least two properties 
 (e.g. title and rating) and displays 
 all the films which match the search. 
 Use a prepared statement [link] to 
 perform your query.
 Submit the file along with a
README.txt containing the URL 
through which I can access your page.
*/

?>