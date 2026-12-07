import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;

public final class FileStore {
    private static final Path DIR = Paths.get("data");
    private static final Path USERS = DIR.resolve("users.txt");
    private static final Path MOVIES = DIR.resolve("movies.txt");
    private static final Path THEATRES = DIR.resolve("theatres.txt");
    private static final Path SHOWS = DIR.resolve("shows.txt");
    private static final Path BOOKINGS = DIR.resolve("bookings.txt");

    private FileStore() { }

    private static String enc(String value) {
        return Base64.getEncoder().encodeToString(value.getBytes(StandardCharsets.UTF_8));
    }
    private static String dec(String value) {
        return new String(Base64.getDecoder().decode(value), StandardCharsets.UTF_8);
    }
    private static List<String> read(Path file) throws IOException {
        return Files.readAllLines(file, StandardCharsets.UTF_8);
    }
    private static void write(Path file, List<String> lines) throws IOException {
        Files.write(file, lines, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }

    public static void initialize() throws IOException {
        Files.createDirectories(DIR);
        for (Path file : Arrays.asList(USERS, MOVIES, THEATRES, SHOWS, BOOKINGS)) {
            if (Files.notExists(file)) Files.createFile(file);
        }
        if (loadUsers().isEmpty()) saveUsers(Arrays.asList(new User("admin", "admin123", "ADMIN")));
        if (loadMovies().isEmpty()) saveMovies(Arrays.asList(
                new Movie("M101", "RRR", "Action", 187, 8.5, "An action drama about friendship."),
                new Movie("M102", "Baahubali", "Fantasy", 159, 8.0, "A historical fantasy adventure."),
                new Movie("M103", "Pushpa", "Action", 179, 7.8, "An action drama.")));
        if (loadTheatres().isEmpty()) saveTheatres(Arrays.asList(
                new Theatre("T101", "PVR Cinemas", "Guntur"),
                new Theatre("T102", "INOX", "Vijayawada")));
        if (loadShows().isEmpty()) saveShows(Arrays.asList(
                new Show("S101", "M101", "T101", "2026-12-10", "10:00 AM", 150),
                new Show("S102", "M102", "T101", "2026-12-10", "02:00 PM", 180),
                new Show("S103", "M103", "T102", "2026-12-10", "06:00 PM", 200)));
    }

    public static List<User> loadUsers() throws IOException {
        List<User> result = new ArrayList<>();
        for (String line : read(USERS)) {
            String[] p = line.split("\\|", -1);
            if (p.length == 3) try { result.add(new User(dec(p[0]), dec(p[1]), dec(p[2]))); }
            catch (IllegalArgumentException ignored) { /* Ignore damaged records. */ }
        }
        return result;
    }
    public static void saveUsers(List<User> users) throws IOException {
        List<String> lines = new ArrayList<>();
        for (User u : users) lines.add(enc(u.getUsername()) + "|" + enc(u.getPassword()) + "|" + enc(u.getRole()));
        write(USERS, lines);
    }

    public static List<Movie> loadMovies() throws IOException {
        List<Movie> result = new ArrayList<>();
        for (String line : read(MOVIES)) {
            String[] p = line.split("\\|", -1);
            if (p.length == 6) try { result.add(new Movie(dec(p[0]), dec(p[1]), dec(p[2]),
                    Integer.parseInt(p[3]), Double.parseDouble(p[4]), dec(p[5]))); }
            catch (IllegalArgumentException ignored) { /* Ignore damaged records. */ }
        }
        return result;
    }
    public static void saveMovies(List<Movie> movies) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Movie m : movies) lines.add(enc(m.getId()) + "|" + enc(m.getTitle()) + "|" + enc(m.getGenre()) + "|"
                + m.getDuration() + "|" + m.getRating() + "|" + enc(m.getDescription()));
        write(MOVIES, lines);
    }

    public static List<Theatre> loadTheatres() throws IOException {
        List<Theatre> result = new ArrayList<>();
        for (String line : read(THEATRES)) {
            String[] p = line.split("\\|", -1);
            if (p.length == 3) try { result.add(new Theatre(dec(p[0]), dec(p[1]), dec(p[2]))); }
            catch (IllegalArgumentException ignored) { /* Ignore damaged records. */ }
        }
        return result;
    }
    public static void saveTheatres(List<Theatre> theatres) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Theatre t : theatres) lines.add(enc(t.getId()) + "|" + enc(t.getName()) + "|" + enc(t.getLocation()));
        write(THEATRES, lines);
    }

    public static List<Show> loadShows() throws IOException {
        List<Show> result = new ArrayList<>();
        for (String line : read(SHOWS)) {
            String[] p = line.split("\\|", -1);
            if (p.length == 6) try { result.add(new Show(dec(p[0]), dec(p[1]), dec(p[2]), dec(p[3]), dec(p[4]), Double.parseDouble(p[5]))); }
            catch (IllegalArgumentException ignored) { /* Ignore damaged records. */ }
        }
        return result;
    }
    public static void saveShows(List<Show> shows) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Show s : shows) lines.add(enc(s.getId()) + "|" + enc(s.getMovieId()) + "|" + enc(s.getTheatreId()) + "|"
                + enc(s.getDate()) + "|" + enc(s.getTime()) + "|" + s.getPrice());
        write(SHOWS, lines);
    }

    public static List<Booking> loadBookings() throws IOException {
        List<Booking> result = new ArrayList<>();
        for (String line : read(BOOKINGS)) {
            String[] p = line.split("\\|", -1);
            if (p.length == 8) try { result.add(new Booking(dec(p[0]), dec(p[1]), dec(p[2]), dec(p[3]),
                    Double.parseDouble(p[4]), dec(p[5]), dec(p[6]), dec(p[7]))); }
            catch (IllegalArgumentException ignored) { /* Ignore damaged records. */ }
        }
        return result;
    }
    public static void saveBookings(List<Booking> bookings) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Booking b : bookings) lines.add(enc(b.getId()) + "|" + enc(b.getUsername()) + "|" + enc(b.getShowId()) + "|"
                + enc(b.getSeats()) + "|" + b.getTotal() + "|" + enc(b.getPaymentMethod()) + "|"
                + enc(b.getStatus()) + "|" + enc(b.getBookedAt()));
        write(BOOKINGS, lines);
    }
}
