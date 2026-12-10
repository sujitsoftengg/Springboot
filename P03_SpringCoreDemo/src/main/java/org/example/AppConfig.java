package org.example;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan("org.example")
public class AppConfig {

    @Bean
    @Qualifier("Sujit")
    public Users createUser(){
        return new Users("Sujit Tomar", 26);
    }

    @Bean
    @Qualifier("Rohit")
    public Users createNewUser(){
        return new Users("Rohit Singh", 29);
    }

    @Bean
    @Primary
    public Users createAnotherUser() {
        return new Users("Rahul", 24);
    }

}
