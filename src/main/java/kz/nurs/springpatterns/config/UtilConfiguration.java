package kz.nurs.springpatterns.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Random;

@Configuration // Это "завод" конфигураций для Spring
public class UtilConfiguration {

    @Bean // Spring вызовет этот метод один раз при старте
    public Random randomGenerator() {
        // Здесь можно добавить любую сложную логику настройки
        return new Random(100);
    }
}
