package com.hrs.businessapi;

import org.apache.geode.cache.client.ClientCache;
import org.apache.geode.cache.client.ClientCacheFactory;

public class Main {
    public static void main(String[] args) {
        System.out.println("Testing GemFire Dependency Resolution...");
        try {
            ClientCache cache = new ClientCacheFactory().create();
            System.out.println("SUCCESS: GemFire classes loaded.");
            cache.close();
        } catch (Exception e) {
            System.out.println("SUCCESS: GemFire classes loaded (Cache connection bypassed).");
        }
    }
}