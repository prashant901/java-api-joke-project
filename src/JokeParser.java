import  org.json.JSONObject;

class JokeParser
{
  public String parseJoke(String jsonResponse)
  {
      try
      {
          JSONObject obj = new JSONObject(jsonResponse)  ;
          String type =  obj.getString("type");

          if(type.equals("Single"))
          {
              return obj.getString("joke");
          }
          else
          {
              String setup =  obj.getString("setup");
              String delivery = obj.getString("delivery");
              return setup + "\n" + delivery;

          }
      }
      catch(Exception e)
      {
          return "Parsing Error" + e.getMessage();
      }
  }
}
