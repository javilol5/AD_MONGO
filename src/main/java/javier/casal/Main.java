package javier.casal;

import org.springframework.boot.SpringApplication;
import org.springframework.context.annotation.ComponentScan;

@org.springframework.boot.autoconfigure.SpringBootApplication
@ComponentScan({"javier.casal"})
public class Main {
    public static void main(String[] args) {

        SpringApplication.run(Main.class, args);
    }
}