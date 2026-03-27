import java.io.BufferedReader;
import  java.io.InputStreamReader;
import  java.net.HttpURLConnection;
import  java.net.URL;

class ApiService {
    public String fetchJoke()
    {
        String apiUrl = "https://v2.jokeapi.dev/joke/Programming";

        try
        {
            URL url = new URL(apiUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection() ;
            conn.setRequestMethod("GET");
            BufferedReader reader  = new BufferedReader( new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new   StringBuilder();
            String line ;

            while((line = reader.readLine()) !=null )
            {
               response.append(line);
            }
            reader.close();
            return response.toString();
        }
        catch(Exception e)
        {
            return "Error: " + e.getMessage();
        }
    }
}
