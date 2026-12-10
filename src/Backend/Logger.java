package Backend;

import java.util.*;
import java.time.Instant;
import java.io.*;
import java.nio.file.*;

public class Logger {
    private final String path;
    public Logger(String path){
        this.path = path;
    }

    public void log(String thing){
        /*String payload = "["+Instant.now().getEpochSecond()+"]"+thing;
        IO.println(payload);
        try {
            Files.writeString(Path.of(path), payload);
        } catch (IOException e) {
            e.printStackTrace();
        }*/ //removed temporarily for demo
    }
}
