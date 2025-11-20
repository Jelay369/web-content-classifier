package org.axe.theme.classifier;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ThemeClassifierApplication{
    public static void main( String[] args )
    {
        SpringApplication.run(ThemeClassifierApplication.class, args);
        System.out.println( "Hello World!" );
    }
}
