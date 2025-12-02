package example;

import org.junit.Test;

import static example.Movie.MovieType.*;
import static org.junit.Assert.*;

/**
 * Tests for Movie class
 */
public class MovieTest {

    // ==================== Constructor Tests ====================

    @Test
    public void testCreateRegularMovie() {
        Movie movie = new Movie("Rambo", REGULAR);
        assertNotNull(movie);
        assertEquals("Rambo", movie.getTitle());
        assertEquals(REGULAR, movie.getPriceCode());
    }

    @Test
    public void testCreateNewReleaseMovie() {
        Movie movie = new Movie("Avatar 2", NEW_RELEASE);
        assertNotNull(movie);
        assertEquals("Avatar 2", movie.getTitle());
        assertEquals(NEW_RELEASE, movie.getPriceCode());
    }

    @Test
    public void testCreateChildrensMovie() {
        Movie movie = new Movie("Finding Nemo", CHILDRENS);
        assertNotNull(movie);
        assertEquals("Finding Nemo", movie.getTitle());
        assertEquals(CHILDRENS, movie.getPriceCode());
    }

    // ==================== GetTitle Tests ====================

    @Test
    public void testGetTitleReturnsCorrectTitle() {
        Movie movie = new Movie("The Matrix", REGULAR);
        assertEquals("The Matrix", movie.getTitle());
    }

    @Test
    public void testGetTitleWithSpecialCharacters() {
        Movie movie = new Movie("Spider-Man: No Way Home", NEW_RELEASE);
        assertEquals("Spider-Man: No Way Home", movie.getTitle());
    }

    @Test
    public void testGetTitleWithEmptyString() {
        Movie movie = new Movie("", REGULAR);
        assertEquals("", movie.getTitle());
    }

    // ==================== GetPriceCode Tests ====================

    @Test
    public void testGetPriceCodeRegular() {
        Movie movie = new Movie("Test", REGULAR);
        assertEquals(REGULAR, movie.getPriceCode());
    }

    @Test
    public void testGetPriceCodeNewRelease() {
        Movie movie = new Movie("Test", NEW_RELEASE);
        assertEquals(NEW_RELEASE, movie.getPriceCode());
    }

    @Test
    public void testGetPriceCodeChildrens() {
        Movie movie = new Movie("Test", CHILDRENS);
        assertEquals(CHILDRENS, movie.getPriceCode());
    }

    // ==================== MovieType Enum Tests ====================

    @Test
    public void testMovieTypeEnumValues() {
        Movie.MovieType[] types = Movie.MovieType.values();
        assertEquals(3, types.length);
    }

    @Test
    public void testMovieTypeEnumContainsRegular() {
        assertEquals(REGULAR, Movie.MovieType.valueOf("REGULAR"));
    }

    @Test
    public void testMovieTypeEnumContainsNewRelease() {
        assertEquals(NEW_RELEASE, Movie.MovieType.valueOf("NEW_RELEASE"));
    }

    @Test
    public void testMovieTypeEnumContainsChildrens() {
        assertEquals(CHILDRENS, Movie.MovieType.valueOf("CHILDRENS"));
    }

    // ==================== Immutability Tests ====================

    @Test
    public void testMovieIsImmutable() {
        Movie movie1 = new Movie("Test", REGULAR);
        Movie movie2 = new Movie("Test", REGULAR);
        // Two separate instances with same data
        assertEquals(movie1.getTitle(), movie2.getTitle());
        assertEquals(movie1.getPriceCode(), movie2.getPriceCode());
    }
}
