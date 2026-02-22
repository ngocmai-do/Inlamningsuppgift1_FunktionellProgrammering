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

        final String username = propertiesFile.getProperty("username");
        final String password = propertiesFile.getProperty("password");
        final String cluster = propertiesFile.getProperty("cluster");

        final String uri = "mongodb+srv://" + username + ":" + password + "@" + cluster + ".mongodb.net/?retryWrites=true&w=majority";

        try (MongoClient mongoClient = MongoClients.create(uri)) {
            MongoDatabase database = mongoClient.getDatabase("sample_mflix");
            MongoCollection<Document> moviesCollection = database.getCollection("movies");


            List<Movie> movieList = new ArrayList<>();

            for (Document doc : moviesCollection.find(new Document("year", 1975))) {
                {
                    movieList.add(Movie.fromDocument(doc));
                }
            }


            final MovieQuery movieQuery = new MovieQuery();

            IO.println("Amount of movies: "+movieQuery.howManyMovies(movieList));
            IO.println("Length of longest movie: "+ movieQuery.lengthOfLongestMovie(movieList));
            IO.println("Amount of unique genres: "+movieQuery.howManyUniqueGenres(movieList));
            IO.println("Actors in highest rated movie: "+movieQuery.actorsInHighestRatedMovie(movieList));
            IO.println("Movie with fewest actors: "+movieQuery.movieWithTheFewestActorsListed(movieList));
            IO.println("Amount of actors in more movies: "+movieQuery.amountOfActorsInMoreThanOneMovie(movieList));
            IO.println("Actor in the most movies: "+movieQuery.actorInTheMostMovies(movieList));
            IO.println("Amount of unique languages: "+movieQuery.allUniqueLanguages(movieList));
            IO.println("Has doublette titles: "+movieQuery.anyDoubletteTitles(movieList));

            //högre ordningens funktioner
            IO.println("\nHögre ordningens funktioner:");
            IO.println("Amount of unique genres: "+movieQuery.uniqueQuery(movieList, movieQuery.uniqueGenres));
            IO.println("Amount of unique languages: "+movieQuery.uniqueQuery(movieList, movieQuery.uniqueLanguages));


        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
