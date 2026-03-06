package com.pranav;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.boot.hibernate.autoconfigure.HibernateJpaAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class, HibernateJpaAutoConfiguration.class})
public class MultipleDbsApplication {

    public static void main(String[] args) {
        SpringApplication.run(MultipleDbsApplication.class, args);

        System.out.println(" ++++++++++++++++++ Application Started +++++++++++");
    }

}
