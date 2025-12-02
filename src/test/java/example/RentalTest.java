package example;

import org.junit.Test;

import static example.Movie.MovieType.*;
import static org.junit.Assert.*;

/**
 * Tests for Rental class
 */
public class RentalTest {

    // ==================== Constructor Tests ====================

    @Test
    public void testCreateRentalWithRegularMovie() {
        Movie movie = new Movie("Rambo", REGULAR);
        Rental rental = new Rental(movie, 3);
        assertNotNull(rental);
        assertEquals(movie, rental.getMovie());
        assertEquals(3, rental.getDaysRented());
    }

    @Test
    public void testCreateRentalWithNewReleaseMovie() {
        Movie movie = new Movie("Avatar 2", NEW_RELEASE);
        Rental rental = new Rental(movie, 5);
        assertNotNull(rental);
        assertEquals(movie, rental.getMovie());
        assertEquals(5, rental.getDaysRented());
    }

    @Test
    public void testCreateRentalWithChildrensMovie() {
        Movie movie = new Movie("Finding Nemo", CHILDRENS);
        Rental rental = new Rental(movie, 4);
        assertNotNull(rental);
        assertEquals(movie, rental.getMovie());
        assertEquals(4, rental.getDaysRented());
    }

    // ==================== GetDaysRented Tests ====================

    @Test
    public void testGetDaysRentedOneDday() {
        Movie movie = new Movie("Test", REGULAR);
        Rental rental = new Rental(movie, 1);
        assertEquals(1, rental.getDaysRented());
    }

    @Test
    public void testGetDaysRentedMultipleDays() {
        Movie movie = new Movie("Test", REGULAR);
        Rental rental = new Rental(movie, 7);
        assertEquals(7, rental.getDaysRented());
    }

    @Test
    public void testGetDaysRentedZeroDays() {
        Movie movie = new Movie("Test", REGULAR);
        Rental rental = new Rental(movie, 0);
        assertEquals(0, rental.getDaysRented());
    }

    @Test
    public void testGetDaysRentedLongPeriod() {
        Movie movie = new Movie("Test", REGULAR);
        Rental rental = new Rental(movie, 30);
        assertEquals(30, rental.getDaysRented());
    }

    // ==================== GetMovie Tests ====================

    @Test
    public void testGetMovieReturnsCorrectMovie() {
        Movie movie = new Movie("The Matrix", NEW_RELEASE);
        Rental rental = new Rental(movie, 2);
        assertSame(movie, rental.getMovie());
    }

    @Test
    public void testGetMovieTitle() {
        Movie movie = new Movie("Inception", REGULAR);
        Rental rental = new Rental(movie, 3);
        assertEquals("Inception", rental.getMovie().getTitle());
    }

    @Test
    public void testGetMoviePriceCode() {
        Movie movie = new Movie("Toy Story", CHILDRENS);
        Rental rental = new Rental(movie, 2);
        assertEquals(CHILDRENS, rental.getMovie().getPriceCode());
    }

    // ==================== Multiple Rentals Tests ====================

    @Test
    public void testDifferentRentalsAreSeparate() {
        Movie movie1 = new Movie("Movie 1", REGULAR);
        Movie movie2 = new Movie("Movie 2", NEW_RELEASE);
        Rental rental1 = new Rental(movie1, 2);
        Rental rental2 = new Rental(movie2, 5);

        assertNotSame(rental1.getMovie(), rental2.getMovie());
        assertNotEquals(rental1.getDaysRented(), rental2.getDaysRented());
    }

    @Test
    public void testSameMovieDifferentRentalPeriods() {
        Movie movie = new Movie("Test Movie", REGULAR);
        Rental rental1 = new Rental(movie, 2);
        Rental rental2 = new Rental(movie, 5);

        assertSame(rental1.getMovie(), rental2.getMovie());
        assertNotEquals(rental1.getDaysRented(), rental2.getDaysRented());
    }
}
