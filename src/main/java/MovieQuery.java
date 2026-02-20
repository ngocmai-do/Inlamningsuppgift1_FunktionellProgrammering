import java.util.*;

public class MovieQuery {

    //Hur många filmer gjordes 1975 (enligt vårt data). Returnera ett tal
    public long howManyMovies (List<Movie> movieList) {
        return movieList.stream().count();
    }

    //Hitta längden på den film som var längst (högst runtime). Returnera ett tal.
    public int lengthOfLongestMovie (List<Movie> movieList) {
        return movieList.stream().map(m -> m.getRuntime()).mapToInt(Integer::valueOf).summaryStatistics().getMax();
    }

    //Hur många UNIKA genrer hade filmerna från 1975. Returnera ett tal.
    public long howManyUniqueGenres (List<Movie> movieList) {
        return movieList.stream().flatMap(m -> m.getGenres().stream()).distinct().count();
    }

    //Vilka skådisar som spelade i den film som hade högst imdb-rating. Returnera en List<String> med deras namn.
    public List<String> actorsInHighestRatedMovie (List<Movie> movieList) {
        double imdbRating = movieList.stream().mapToDouble(Movie::getImdbRating).max().orElse(0.0);
        return movieList.stream().filter(m -> m.getImdbRating() == imdbRating).flatMap(m -> m.getCast().stream()).toList();
    }

    //Vad är titeln på den film som hade minst antal skådisar listade? Returnera en String.
    public String movieWithTheFewestActorsListed (List<Movie> movieList) {
        int leastActor = movieList.stream().mapToInt(m -> m.getCast().size()).min().orElse(0);
        return movieList.stream().filter(m -> m.getCast().size() == leastActor).map(Movie::getTitle).findFirst().orElse(null);
    }

    //Hur många skådisar var med i mer än 1 film? Returnera ett tal.

    //Vad hette den skådis som var med i flest filmer? Returnera en String

    //Hur många UNIKA språk har filmerna? Returnera ett tal.

    //Finns det någon titel som mer än en film har? Returnera en bool.
}
