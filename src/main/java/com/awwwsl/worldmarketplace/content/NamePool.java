package com.awwwsl.worldmarketplace.content;

import com.awwwsl.worldmarketplace.WorldmarketplaceMod;
import com.google.gson.stream.JsonReader;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class NamePool {
    private NamePool() {
    }
    public static NamePool load(File worldmarketplace) throws IOException {
        try(JsonReader reader = new JsonReader(new FileReader(worldmarketplace))) {
            return WorldmarketplaceMod.GSON.fromJson(reader, NamePool.class);
        }
    }
    public static void write(NamePool namePool, File worldmarketplace) throws IOException {
        WorldmarketplaceMod.GSON.toJson(namePool, NamePool.class, WorldmarketplaceMod.GSON.newJsonWriter(new FileWriter(worldmarketplace)));
    }
    public static NamePool defaultPool() {
        return new NamePool();
    }
}
