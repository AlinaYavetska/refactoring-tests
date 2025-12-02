package example;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static example.Movie.MovieType.*;
import static org.junit.Assert.*;

/**
 * Tests for Customer class - covers all pricing scenarios and frequent renter points
 */
public class CustomerTest {

    // ==================== Constructor and GetName Tests ====================

    @Test
    public void testCreateCustomer() {
        Customer customer = new Customer("John Doe", new ArrayList<>());
        assertNotNull(customer);
        assertEquals("John Doe", customer.getName());
    }

    @Test
    public void testGetNameReturnsCorrectName() {
        Customer customer = new Customer("Jane Smith", new ArrayList<>());
        assertEquals("Jane Smith", customer.getName());
    }

    @Test
    public void testCustomerWithEmptyName() {
        Customer customer = new Customer("", new ArrayList<>());
        assertEquals("", customer.getName());
    }

    // ==================== Statement Header Tests ====================

    @Test
    public void testStatementContainsCustomerName() {
        Customer customer = new Customer("John Doe", new ArrayList<>());
        String statement = customer.statement();
        assertTrue(statement.contains("Rental Record for John Doe"));
    }

    @Test
    public void testStatementWithNoRentals() {
        Customer customer = new Customer("John", new ArrayList<>());
        String statement = customer.statement();
        assertTrue(statement.contains("Amount owed is 0.0"));
        assertTrue(statement.contains("You earned 0 frequent renter points"));
    }

    // ==================== REGULAR Movie Pricing Tests ====================
    // REGULAR: Base $2, if > 2 days: +$1.5 per extra day

    @Test
    public void testRegularMovieOneDay() {
        Movie movie = new Movie("Rambo", REGULAR);
        Rental rental = new Rental(movie, 1);
        Customer customer = new Customer("John", List.of(rental));

        String statement = customer.statement();
        assertTrue(statement.contains("Rambo\t2.0"));
        assertTrue(statement.contains("Amount owed is 2.0"));
    }

    @Test
    public void testRegularMovieTwoDays() {
        Movie movie = new Movie("Rambo", REGULAR);
        Rental rental = new Rental(movie, 2);
        Customer customer = new Customer("John", List.of(rental));

        String statement = customer.statement();
        assertTrue(statement.contains("Rambo\t2.0"));
        assertTrue(statement.contains("Amount owed is 2.0"));
    }

    @Test
    public void testRegularMovieThreeDays() {
        // 2 + (3-2) * 1.5 = 2 + 1.5 = 3.5
        Movie movie = new Movie("Rambo", REGULAR);
        Rental rental = new Rental(movie, 3);
        Customer customer = new Customer("John", List.of(rental));

        String statement = customer.statement();
        assertTrue(statement.contains("Rambo\t3.5"));
        assertTrue(statement.contains("Amount owed is 3.5"));
    }

    @Test
    public void testRegularMovieFiveDays() {
        // 2 + (5-2) * 1.5 = 2 + 4.5 = 6.5
        Movie movie = new Movie("Rambo", REGULAR);
        Rental rental = new Rental(movie, 5);
        Customer customer = new Customer("John", List.of(rental));

        String statement = customer.statement();
        assertTrue(statement.contains("Rambo\t6.5"));
        assertTrue(statement.contains("Amount owed is 6.5"));
    }

    // ==================== NEW_RELEASE Movie Pricing Tests ====================
    // NEW_RELEASE: $3 per day

    @Test
    public void testNewReleaseMovieOneDay() {
        Movie movie = new Movie("Avatar 2", NEW_RELEASE);
        Rental rental = new Rental(movie, 1);
        Customer customer = new Customer("John", List.of(rental));

        String statement = customer.statement();
        assertTrue(statement.contains("Avatar 2\t3.0"));
        assertTrue(statement.contains("Amount owed is 3.0"));
    }

    @Test
    public void testNewReleaseMovieTwoDays() {
        // 2 * 3 = 6
        Movie movie = new Movie("Avatar 2", NEW_RELEASE);
        Rental rental = new Rental(movie, 2);
        Customer customer = new Customer("John", List.of(rental));

        String statement = customer.statement();
        assertTrue(statement.contains("Avatar 2\t6.0"));
        assertTrue(statement.contains("Amount owed is 6.0"));
    }

    @Test
    public void testNewReleaseMovieFiveDays() {
        // 5 * 3 = 15
        Movie movie = new Movie("Avatar 2", NEW_RELEASE);
        Rental rental = new Rental(movie, 5);
        Customer customer = new Customer("John", List.of(rental));

        String statement = customer.statement();
        assertTrue(statement.contains("Avatar 2\t15.0"));
        assertTrue(statement.contains("Amount owed is 15.0"));
    }

    // ==================== CHILDRENS Movie Pricing Tests ====================
    // CHILDRENS: Base $1.5, if > 3 days: +$1.5 per extra day

    @Test
    public void testChildrensMovieOneDay() {
        Movie movie = new Movie("Finding Nemo", CHILDRENS);
        Rental rental = new Rental(movie, 1);
        Customer customer = new Customer("John", List.of(rental));

        String statement = customer.statement();
        assertTrue(statement.contains("Finding Nemo\t1.5"));
        assertTrue(statement.contains("Amount owed is 1.5"));
    }

    @Test
    public void testChildrensMovieThreeDays() {
        Movie movie = new Movie("Finding Nemo", CHILDRENS);
        Rental rental = new Rental(movie, 3);
        Customer customer = new Customer("John", List.of(rental));

        String statement = customer.statement();
        assertTrue(statement.contains("Finding Nemo\t1.5"));
        assertTrue(statement.contains("Amount owed is 1.5"));
    }

    @Test
    public void testChildrensMovieFourDays() {
        // 1.5 + (4-3) * 1.5 = 1.5 + 1.5 = 3.0
        Movie movie = new Movie("Finding Nemo", CHILDRENS);
        Rental rental = new Rental(movie, 4);
        Customer customer = new Customer("John", List.of(rental));

        String statement = customer.statement();
        assertTrue(statement.contains("Finding Nemo\t3.0"));
        assertTrue(statement.contains("Amount owed is 3.0"));
    }

    @Test
    public void testChildrensMovieSixDays() {
        // 1.5 + (6-3) * 1.5 = 1.5 + 4.5 = 6.0
        Movie movie = new Movie("Finding Nemo", CHILDRENS);
        Rental rental = new Rental(movie, 6);
        Customer customer = new Customer("John", List.of(rental));

        String statement = customer.statement();
        assertTrue(statement.contains("Finding Nemo\t6.0"));
        assertTrue(statement.contains("Amount owed is 6.0"));
    }

    // ==================== Frequent Renter Points Tests ====================
    // 1 point per rental, +1 bonus for NEW_RELEASE > 1 day

    @Test
    public void testFrequentRenterPointsOneRegularRental() {
        Movie movie = new Movie("Test", REGULAR);
        Rental rental = new Rental(movie, 3);
        Customer customer = new Customer("John", List.of(rental));

        String statement = customer.statement();
        assertTrue(statement.contains("You earned 1 frequent renter points"));
    }

    @Test
    public void testFrequentRenterPointsNewReleaseOneDay() {
        // No bonus - only 1 day
        Movie movie = new Movie("Test", NEW_RELEASE);
        Rental rental = new Rental(movie, 1);
        Customer customer = new Customer("John", List.of(rental));

        String statement = customer.statement();
        assertTrue(statement.contains("You earned 1 frequent renter points"));
    }

    @Test
    public void testFrequentRenterPointsNewReleaseTwoDays() {
        // 1 + 1 bonus = 2 points
        Movie movie = new Movie("Test", NEW_RELEASE);
        Rental rental = new Rental(movie, 2);
        Customer customer = new Customer("John", List.of(rental));

        String statement = customer.statement();
        assertTrue(statement.contains("You earned 2 frequent renter points"));
    }

    @Test
    public void testFrequentRenterPointsChildrensMovie() {
        Movie movie = new Movie("Test", CHILDRENS);
        Rental rental = new Rental(movie, 5);
        Customer customer = new Customer("John", List.of(rental));

        String statement = customer.statement();
        assertTrue(statement.contains("You earned 1 frequent renter points"));
    }

    // ==================== Multiple Rentals Tests ====================

    @Test
    public void testMultipleRentalsAllTypes() {
        Movie regular = new Movie("Rambo", REGULAR);
        Movie newRelease = new Movie("Avatar 2", NEW_RELEASE);
        Movie childrens = new Movie("Finding Nemo", CHILDRENS);

        List<Rental> rentals = List.of(
                new Rental(regular, 3),      // 2 + 1.5 = 3.5
                new Rental(newRelease, 2),   // 2 * 3 = 6.0
                new Rental(childrens, 4)     // 1.5 + 1.5 = 3.0
        );
        // Total: 3.5 + 6.0 + 3.0 = 12.5

        Customer customer = new Customer("John", rentals);
        String statement = customer.statement();

        assertTrue(statement.contains("Rambo\t3.5"));
        assertTrue(statement.contains("Avatar 2\t6.0"));
        assertTrue(statement.contains("Finding Nemo\t3.0"));
        assertTrue(statement.contains("Amount owed is 12.5"));
        // Points: 1 + 2 (new release bonus) + 1 = 4
        assertTrue(statement.contains("You earned 4 frequent renter points"));
    }

    @Test
    public void testMultipleRegularMovies() {
        Movie movie1 = new Movie("Movie 1", REGULAR);
        Movie movie2 = new Movie("Movie 2", REGULAR);

        List<Rental> rentals = List.of(
                new Rental(movie1, 1),  // 2.0
                new Rental(movie2, 4)   // 2 + 3 = 5.0
        );
        // Total: 7.0

        Customer customer = new Customer("John", rentals);
        String statement = customer.statement();

        assertTrue(statement.contains("Amount owed is 7.0"));
        assertTrue(statement.contains("You earned 2 frequent renter points"));
    }

    @Test
    public void testMultipleNewReleaseMovies() {
        Movie movie1 = new Movie("New 1", NEW_RELEASE);
        Movie movie2 = new Movie("New 2", NEW_RELEASE);

        List<Rental> rentals = List.of(
                new Rental(movie1, 3),  // 9.0, 2 points (1 + bonus)
                new Rental(movie2, 1)   // 3.0, 1 point
        );
        // Total: 12.0, 3 points

        Customer customer = new Customer("John", rentals);
        String statement = customer.statement();

        assertTrue(statement.contains("Amount owed is 12.0"));
        assertTrue(statement.contains("You earned 3 frequent renter points"));
    }

    // ==================== Statement Format Tests ====================

    @Test
    public void testStatementFormat() {
        Movie movie = new Movie("Test Movie", REGULAR);
        Rental rental = new Rental(movie, 1);
        Customer customer = new Customer("John Doe", List.of(rental));

        String statement = customer.statement();

        // Check format
        assertTrue(statement.startsWith("Rental Record for John Doe\n"));
        assertTrue(statement.contains("\tTest Movie\t2.0\n"));
        assertTrue(statement.contains("Amount owed is 2.0\n"));
        assertTrue(statement.endsWith("You earned 1 frequent renter points"));
    }

    @Test
    public void testStatementContainsAllMovies() {
        Movie movie1 = new Movie("Movie A", REGULAR);
        Movie movie2 = new Movie("Movie B", NEW_RELEASE);
        Movie movie3 = new Movie("Movie C", CHILDRENS);

        List<Rental> rentals = List.of(
                new Rental(movie1, 1),
                new Rental(movie2, 1),
                new Rental(movie3, 1)
        );

        Customer customer = new Customer("John", rentals);
        String statement = customer.statement();

        assertTrue(statement.contains("Movie A"));
        assertTrue(statement.contains("Movie B"));
        assertTrue(statement.contains("Movie C"));
    }

    // ==================== Edge Cases Tests ====================

    @Test
    public void testEmptyRentalsList() {
        Customer customer = new Customer("John", new ArrayList<>());
        String statement = customer.statement();

        assertTrue(statement.contains("Rental Record for John"));
        assertTrue(statement.contains("Amount owed is 0.0"));
        assertTrue(statement.contains("You earned 0 frequent renter points"));
    }

    @Test
    public void testLongRentalPeriodRegular() {
        // 2 + (30-2) * 1.5 = 2 + 42 = 44
        Movie movie = new Movie("Test", REGULAR);
        Rental rental = new Rental(movie, 30);
        Customer customer = new Customer("John", List.of(rental));

        String statement = customer.statement();
        assertTrue(statement.contains("Amount owed is 44.0"));
    }

    @Test
    public void testLongRentalPeriodNewRelease() {
        // 30 * 3 = 90
        Movie movie = new Movie("Test", NEW_RELEASE);
        Rental rental = new Rental(movie, 30);
        Customer customer = new Customer("John", List.of(rental));

        String statement = customer.statement();
        assertTrue(statement.contains("Amount owed is 90.0"));
    }

    @Test
    public void testLongRentalPeriodChildrens() {
        // 1.5 + (30-3) * 1.5 = 1.5 + 40.5 = 42.0
        Movie movie = new Movie("Test", CHILDRENS);
        Rental rental = new Rental(movie, 30);
        Customer customer = new Customer("John", List.of(rental));

        String statement = customer.statement();
        assertTrue(statement.contains("Amount owed is 42.0"));
    }

    @Test
    public void testManyRentalsFrequentPoints() {
        List<Rental> rentals = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            rentals.add(new Rental(new Movie("Movie " + i, REGULAR), 1));
        }

        Customer customer = new Customer("John", rentals);
        String statement = customer.statement();

        assertTrue(statement.contains("You earned 10 frequent renter points"));
    }

    @Test
    public void testManyNewReleasesMaxPoints() {
        List<Rental> rentals = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            rentals.add(new Rental(new Movie("New " + i, NEW_RELEASE), 2));
        }
        // 5 rentals * 2 points each = 10 points

        Customer customer = new Customer("John", rentals);
        String statement = customer.statement();

        assertTrue(statement.contains("You earned 10 frequent renter points"));
    }
}
