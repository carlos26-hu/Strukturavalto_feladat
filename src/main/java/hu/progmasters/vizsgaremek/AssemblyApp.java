package hu.progmasters.vizsgaremek;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AssemblyApp {

    public static void main(String[] args) {
        SpringApplication.run(AssemblyApp.class);
    }

    @Bean
    public ModelMapper ModelMapper() {
        return new ModelMapper();
    }

}
