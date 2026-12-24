package demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class App {
    @Value("${app.message}") private String message;
    @Value("${app.environment}") private String environment;
    private final JdbcTemplate jdbc;

    public App(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    public static void main(String[] args) { SpringApplication.run(App.class, args); }

    @GetMapping("/hello")
    public String hello() { return message + " [" + environment + "]"; }

    @GetMapping("/db")
    public String db() {
        jdbc.queryForObject("SELECT 1", Integer.class);
        return "Connexion MySQL OK";
    }
}
