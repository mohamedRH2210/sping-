package tn.esprit.nomprenomclasse3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling   // active les methodes @Scheduled (ex : VehiculeServices.Alert)
public class NomPrenomClasse3Application {

    public static void main(String[] args) {
        SpringApplication.run(NomPrenomClasse3Application.class, args);
    }

}
