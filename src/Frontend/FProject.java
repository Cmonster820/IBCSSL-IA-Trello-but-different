package Frontend;

import Backend.*;
import java.io.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;

public class FProject {
    public final String name;
    public final String description;
    public final long lastModified;
    public final long timeCreated;
    public final String path;

    public FProject(String path) throws IOException {
        Path p = Path.of(path);
        BufferedReader r = Files.newBufferedReader(p,StandardCharsets.UTF_8);    //|ai made this
        String PLine = r.readLine();                                             //|and this
        this.path = path;                                                        //and nothing else
        name = PLine.substring(9,PLine.indexOf("}"));
        PLine = PLine.substring(PLine.indexOf("},{")+3);
        description = PLine.substring(0,PLine.indexOf("}"));
        PLine = PLine.substring(PLine.indexOf("},{")+3);
        lastModified = Long.parseLong(PLine.substring(0,PLine.indexOf("}")));
        PLine = PLine.substring(PLine.indexOf("},{")+3);
        timeCreated = Long.parseLong(PLine.substring(0,PLine.indexOf("}")));
    }
    public FProject(String name, String description, long lastModified, long timeCreated) {
        this.name = name;
        this.description=description;
        this.lastModified=lastModified;
        this.timeCreated=timeCreated;
        this.path = null;
    }
}
