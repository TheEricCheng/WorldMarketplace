package com.awwwsl.worldmarketplace.content;

import com.awwwsl.worldmarketplace.WorldmarketplaceMod;
import com.google.gson.stream.JsonReader;
import lombok.*;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class NamePool {
    private String dummy = "This is a dummy field to ensure the JSON object is not empty.";
    public static NamePool load(File worldmarketplace) throws IOException {
        try(JsonReader reader = new JsonReader(new FileReader(worldmarketplace))) {
            return WorldmarketplaceMod.GSON.fromJson(reader, NamePool.class);
        }
    }
    public static void write(NamePool namePool, File worldmarketplace) throws IOException {
        try(val fileWriter = new FileWriter(worldmarketplace);
            val jsonWriter = WorldmarketplaceMod.GSON.newJsonWriter(fileWriter);
        ) {
                WorldmarketplaceMod.GSON.toJson(namePool, NamePool.class, jsonWriter);
        }
    }
    public static NamePool defaultPool() {
        return new NamePool();
    }
}
