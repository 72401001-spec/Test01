package br.com.cotemig;

import services.SeedService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MusicApiApplication implements CommandLineRunner {

    private final SeedService seedService;

    public MusicApiApplication(SeedService seedService) {
        this.seedService = seedService;
    }

    public static void main(String[] args) {
        SpringApplication.run(MusicApiApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        seedService.doSeed();
    }
}