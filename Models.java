import java.util.Objects;

class User {
    private final String username;
    private final String password;
    private final String role;

    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getRole() { return role; }
}

class Movie {
    private final String id, title, genre, description;
    private final int duration;
    private final double rating;

    public Movie(String id, String title, String genre, int duration, double rating, String description) {
        this.id = id; this.title = title; this.genre = genre;
        this.duration = duration; this.rating = rating; this.description = description;
    }
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public int getDuration() { return duration; }
    public double getRating() { return rating; }
    public String getDescription() { return description; }
}

class Theatre {
    private final String id, name, location;
    public Theatre(String id, String name, String location) {
        this.id = id; this.name = name; this.location = location;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
}

class Show {
    private final String id, movieId, theatreId, date, time;
    private final double price;
    public Show(String id, String movieId, String theatreId, String date, String time, double price) {
        this.id = id; this.movieId = movieId; this.theatreId = theatreId;
        this.date = date; this.time = time; this.price = price;
    }
    public String getId() { return id; }
    public String getMovieId() { return movieId; }
    public String getTheatreId() { return theatreId; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public double getPrice() { return price; }
}

class Booking {
    private final String id, username, showId, seats, paymentMethod, status, bookedAt;
    private final double total;
    public Booking(String id, String username, String showId, String seats, double total,
                   String paymentMethod, String status, String bookedAt) {
        this.id = id; this.username = username; this.showId = showId; this.seats = seats;
        this.total = total; this.paymentMethod = paymentMethod; this.status = status; this.bookedAt = bookedAt;
    }
    public String getId() { return id; }
    public String getUsername() { return username; }
    public String getShowId() { return showId; }
    public String getSeats() { return seats; }
    public double getTotal() { return total; }
    public String getPaymentMethod() { return paymentMethod; }
    public String getStatus() { return status; }
    public String getBookedAt() { return bookedAt; }
}
