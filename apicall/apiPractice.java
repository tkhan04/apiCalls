import java.net.http.HttpClient;

public class apiPractice {

    private String apiUrl = "http://api.weatherstack.com/current?access_key=66ac6a02ebcc19ed00f3b6312ffaefd9&query=?";
    HttpClient client;

    public apiPractice(){
            //create an http client 
            client = HttpClient.newHttpClient();
        
        try {
            
        } catch (Exception e) {
            // TODO: handle exception
        }
    }


    public static void main(String[] args){
        new apiPractice();
    }
}
