public class Main {
    public static void main(String[] args)
    {
        System.out.println("\uD83D\uDE02 Fetching a random joke...\\n");
        ApiService apiService = new ApiService();
        String jsonResponse = apiService.fetchJoke();

        if(jsonResponse.startsWith("Error"))
        {
            System.out.println(jsonResponse);
            return;
        }
        JokeParser parser = new JokeParser();
        String joke =  parser.parseJoke(jsonResponse);
        System.out.println("🎉 Here is your joke:\n");
        System.out.println(joke);
    }
}