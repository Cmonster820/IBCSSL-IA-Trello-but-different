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
        try {
            Files.writeString(Path.of(path), "["+Instant.now().getEpochSecond()+"]"+thing);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
