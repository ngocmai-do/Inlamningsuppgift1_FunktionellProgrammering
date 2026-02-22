import java.util.List;

@FunctionalInterface
public interface MovieQueryInterface {
    long uniqueCount (List<Movie> movieList);
}

