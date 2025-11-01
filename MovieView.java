import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MovieView{

    /*
    Write a Java program called MovieView which uses your web user to connect to the Sakila database. 
    Prompt the user for the first letter of a film name, then display all the films which start with that letter.
    Have the user select one  of the listed films and print all of the actors appearing in that film. 
    Make your program easy to use and understand.
    Use prepared statements for your queries.
    */

    private static final String url = "jdbc:mysql://127.0.0.1:3306/sakila";
    private static final String user = "root";
    private static final String pass = "Rahib2004";

    private static Connection connection;


    public static void getConnection(){

        try {
            connection = DriverManager.getConnection(url, user, pass);
        } catch (SQLException e) {
           System.err.println("Unable to connect");
           connection = null;
        }
    }

    public static List<String> films(String first){
        if(connection == null){
	        throw new IllegalStateException("No Database connection.");
        }
            List<String> commList = new ArrayList<>();
            String query = "select title from sakila.film where title like ?";

        try {

            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, first + "%");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                commList.add(resultSet.getString("title"));
            }
            
        } catch (SQLException e) {

            System.err.println(e.getMessage());


        }
        return commList;
    }


    public static List<List<String>> actors(String film){
        if(connection == null){
            throw new IllegalStateException("No Database connection.");
        }
        List<List<String>> actorList = new ArrayList<>();
        String query = "select a.first_name, a.last_name\n" + 
                        "from sakila.actor a\n" + 
                        "join sakila.film_actor fa ON a.actor_id = fa.actor_id\n" + 
                        "join sakila.film f ON fa.film_id = f.film_id\n" + 
                        "where f.title = ?"; 
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, film);
            ResultSet resSet = ps.executeQuery();
            while (resSet.next()) {
                String firstName = resSet.getString("first_name");
                String lastName = resSet.getString("last_name");
                actorList.add(List.of(firstName, lastName));                
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return actorList;
    }

    public static void main(String[] args) {
        getConnection();
        Scanner in = new Scanner(System.in);
        System.out.print("Hi, please enter the first inital of any film name that we may have access to: ");
        String fist = in.nextLine();
        List<String> filmList = films(fist);
        System.out.println(String.join(", ", filmList));
        System.out.print("Now enter any film to view cast: ");
        String film_actor = in.nextLine();
        List<List<String>> actorFilm = actors(film_actor);
        for (List<String> actor : actorFilm) {
            System.out.println(actor.get(0) + " " + actor.get(1));
        }

        in.close();
    }

}