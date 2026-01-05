package ma.rest.tp11_spring_data_rest.config;

import ma.rest.tp11_spring_data_rest.TypeCompte;
import ma.rest.tp11_spring_data_rest.entities.Client;
import ma.rest.tp11_spring_data_rest.entities.Compte;
import ma.rest.tp11_spring_data_rest.repositories.ClientRepository;
import ma.rest.tp11_spring_data_rest.repositories.CompteRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import java.util.Date;

@Configuration
public class DataInitializer {

    private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);

    @Bean
    CommandLineRunner start(CompteRepository compteRepository, ClientRepository clientRepository,
            RepositoryRestConfiguration restConfiguration) {
        return args -> {
            logger.info("Initializing Data...");
            restConfiguration.exposeIdsFor(Compte.class);

            Client c1 = clientRepository.save(new Client(null, "Amal", "amal@example.com", null));
            Client c2 = clientRepository.save(new Client(null, "Ali", "ali@example.com", null));

            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE, c1));
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.COURANT, c1));
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE, c2));

            compteRepository.findAll().forEach(c -> {
                logger.info("Compte: {}", c.toString());
            });
            logger.info("Data Initialization Completed.");
        };
    }
}
