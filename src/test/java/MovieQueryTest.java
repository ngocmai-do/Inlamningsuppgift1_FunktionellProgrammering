import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MovieQueryTest {

    public List<Movie> setUpMovieList() {
        Movie movie1 = new Movie("573a1391f29313caabcd70b4","The Four Horsemen of the Apocalypse",1921,
                Arrays.asList("Drama","Romance","War"),"Rex Ingram",
                Arrays.asList("Pomeroy Cannon","Josef Swickard","Bridgetta Clark","Rudolph Valentino"),
                7.9,Arrays.asList("French"),150);

        Movie movie2 = new Movie("573a1390f29313caabcd42e8","The Great Train Robbery",1975,
                Arrays.asList("Short","Western"), "Edwin S. Porter",
                Arrays.asList("A.C. Abadie","Gilbert M. 'Broncho Billy' Anderson","George Barnes","Justus D. Barnes"),
                7.4,Arrays.asList("English"),11);

        Movie movie3 = new Movie("573a1390f29313caabcd446f","A Corner in Wheat",1909,
                Arrays.asList("Short","Drama"), "D.W. Griffith",
                Arrays.asList("Frank Powell","Grace Henderson","James Kirkwood","Linda Arvidson","Tula Belle","A.C. Abadie"),
                6.6, Arrays.asList("English"), 14);

        Movie movie4 = new Movie("573a1390f29313caabcd63d6","The Blue Bird",1981,
                Arrays.asList("Fantasy"), "Maurice Tourneur",
                Arrays.asList("Tula Belle","Robin Macdougall","Edwin E. Reed","Emma Lowry","A.C. Abadie"),
                6.6, Arrays.asList("English"),75);

        Movie movie5 = new Movie("573a1390f29313caabcd56df","The Italian",1915,
                Arrays.asList("Drama"), "Reginald Barker",
                Arrays.asList("George Beban","Clara Williams","J. Frank Burke"),
                6.4,Arrays.asList("English","Italian"),78);

        return List.of(movie1,movie2,movie3,movie4,movie5);
    }


    List<Movie> movieList = setUpMovieList();

    MovieQuery mq = new MovieQuery();

    @Test
    public void howManyMoviesTest () {
        assertEquals(mq.howManyMovies(movieList),5);
        assertTrue(mq.howManyMovies(movieList) == 5);
        assertFalse(mq.howManyMovies(movieList) == 4);
        assertFalse(mq.howManyMovies(movieList) == 6);
    }

    @Test
    public void lengthOfLongestMovieTest () {
        assertEquals(mq.lengthOfLongestMovie(movieList),150);
        assertTrue(mq.lengthOfLongestMovie(movieList) != 78);
        assertFalse(mq.lengthOfLongestMovie(movieList) == 49);
    }

    @Test
    public void howManyUniqueGenresTest () {
        assertEquals(mq.howManyUniqueGenres(movieList), 6);
        assertTrue(mq.howManyUniqueGenres(movieList) != 5);
        assertFalse(mq.howManyUniqueGenres(movieList) == 7);
    }

    @Test
    public void actorsInHighestRatedMovieTest () {
        List<String> actorList = mq.actorsInHighestRatedMovie(movieList);

        assertEquals(actorList.size(), 4);
        assertTrue(actorList.contains("Pomeroy Cannon"));
        assertTrue(actorList.contains("Josef Swickard"));
        assertFalse(actorList.contains("Grace Henderson"));
        assertFalse(actorList.contains("Robin Macdougall"));
    }

    @Test
    public void movieWithTheFewestActorsListedTest () {
        assertEquals(mq.movieWithTheFewestActorsListed(movieList),"The Italian");
        assertTrue(mq.movieWithTheFewestActorsListed(movieList).equals("The Italian"));
        assertFalse(mq.movieWithTheFewestActorsListed(movieList).equals("The Blue Bird"));
    }

    @Test
    public void amountOfActorsInMoreThanOneMovieTest () {
        assertEquals(mq.amountOfActorsInMoreThanOneMovie(movieList), 2);
        assertTrue(mq.amountOfActorsInMoreThanOneMovie(movieList) != 1);
        assertFalse(mq.amountOfActorsInMoreThanOneMovie(movieList) == 0);
    }

    @Test
    public void actorInTheMostMoviesTest () {
        assertEquals(mq.actorInTheMostMovies(movieList), "A.C. Abadie");
        assertTrue(mq.actorInTheMostMovies(movieList).equals("A.C. Abadie"));
        assertFalse(mq.actorInTheMostMovies(movieList).equals("Tula Belle"));
    }

    @Test
    public void allUniqueLanguagesTest () {
        assertEquals(mq.allUniqueLanguages(movieList), 3);
        assertTrue(mq.allUniqueLanguages(movieList) != 2);
        assertFalse(mq.allUniqueLanguages(movieList) == 4);
    }

    @Test
    public void anyDoubletteTitlesTest () {
        assertEquals(mq.anyDoubletteTitles(movieList), false);
        assertFalse(mq.anyDoubletteTitles(movieList) == true);
    }

    //högre ordningens funktioner:
    @Test
    public void uniqueQueryTest () {
        //unique genres
        assertEquals(mq.uniqueQuery(movieList,mq.uniqueGenres), 6);
        assertTrue(mq.uniqueQuery(movieList,mq.uniqueGenres) != 5);
        assertFalse(mq.uniqueQuery(movieList,mq.uniqueGenres) == 7);
        //unique languages
        assertEquals(mq.uniqueQuery(movieList,mq.uniqueLanguages), 3);
        assertTrue(mq.uniqueQuery(movieList,mq.uniqueLanguages) != 2);
        assertFalse(mq.uniqueQuery(movieList,mq.uniqueLanguages) == 4);
    }
}
