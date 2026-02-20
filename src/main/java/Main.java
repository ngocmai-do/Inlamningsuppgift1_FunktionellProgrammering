import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class Main {
    private Properties propertiesFile = new Properties();

    void main () {
        try {
            propertiesFile.load(new FileInputStream("src/main/java/file.properties"));
        }
        catch (Exception e){
            e.printStackTrace();
        }

        String username = propertiesFile.getProperty("username");
        String password = propertiesFile.getProperty("password");
        String cluster = propertiesFile.getProperty("cluster");

        String uri = "mongodb+srv://" + username + ":" + password + "@" + cluster + ".mongodb.net/?retryWrites=true&w=majority";

        try (MongoClient mongoClient = MongoClients.create(uri)) {
            MongoDatabase database = mongoClient.getDatabase("sample_mflix");
            MongoCollection<Document> moviesCollection = database.getCollection("movies");


            List<Movie> movieList = new ArrayList<>();

            for (Document doc : moviesCollection.find(new Document("year", 1975))) {
                {
                    movieList.add(Movie.fromDocument(doc));
                }
            }


            MovieQuery movieQuery = new MovieQuery();

            System.out.println("Amount of movies: "+movieQuery.howManyMovies(movieList));
            System.out.println("Length of longest movie: "+ movieQuery.lengthOfLongestMovie(movieList));
            System.out.println("Amount of unique genres: "+movieQuery.howManyUniqueGenres(movieList));
            System.out.println("Actors in highest rated movie: "+movieQuery.actorsInHighestRatedMovie(movieList));
            System.out.println("Movie with fewest actors: "+movieQuery.movieWithTheFewestActorsListed(movieList));
//            System.out.println("Amount of unique languages: "+movieQuery.allUniqueLanguages(movieList));
//            System.out.println("Has doublette titles: "+movieQuery.anyDoubletteTitles(movieList));
//            System.out.println("Amount of actors in more movies: "+movieQuery.amountOfActorsInMoreThanOneMovie(movieList));
//            System.out.println("Actor in the most movies: "+movieQuery.actorInTheMostMovies(movieList));


        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
