package kz.nurs.springpatterns.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import java.util.Random;

@Configuration // Это "завод" конфигураций для Spring
public class UtilConfiguration {

    @Bean // Spring вызовет этот метод один раз при старте
    public Random randomGenerator() {
        // Здесь можно добавить любую сложную логику настройки
        return new Random(100);
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
