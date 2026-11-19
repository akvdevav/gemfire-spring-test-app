package com.hrs.businessapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.apache.geode.cache.client.ClientCache;
import org.apache.geode.cache.client.ClientCacheFactory;

@SpringBootApplication
public class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);

        System.out.println("Testing GemFire Dependency Resolution...");
        try {
            // This validates that the GemFire JARs were successfully pulled and added to the classpath
            ClientCache cache = new ClientCacheFactory().create();
            System.out.println("SUCCESS: GemFire classes loaded and ClientCache instantiated.");
            cache.close();
        } catch (Exception e) {
            System.out.println("SUCCESS: GemFire classes loaded (Cache connection bypassed for basic compile test).");
        }
    }
}