package az.orient.statuscheckservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class StatusCheckServiceApplication {
    static{
        System.out.println("Tetbiq basladi");
    }

    public static void main(String[] args) {
        SpringApplication.run(StatusCheckServiceApplication.class, args);
    }

}
