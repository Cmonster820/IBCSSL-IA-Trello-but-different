package Backend;
import java.util.*;
import java.time.Instant;
import java.io.*;
import java.nio.file.*;
public class Project {
    protected String name;
    protected String description;
    protected ArrayList<TaskCategory> categories;
    protected long lastModified;
    public final long timeCreated;
    protected HashSet<String> names;
    protected ArrayList<TaskTag> tags;

    public Project(String name, String description, ArrayList<TaskCategory> categories, long timeCreated, long lastModified, HashSet<String> names, ArrayList<TaskTag> tags){
        this.name = name;
        this.description=description;
        this.categories=categories;
        this.timeCreated=timeCreated;
        this.lastModified = lastModified;
        this.names = names;
        this.tags = tags;
    }
    public Project(String name, String description) {
        this.name = name;
        this.description = description;
        timeCreated=Instant.now().getEpochSecond();
        lastModified=Instant.now().getEpochSecond();
    }
    public void transmogrify(){
        lastModified=Instant.now().getEpochSecond();
    }
    public void rename(String name){
        this.name = name;
        this.transmogrify();
    }
    public String getName(){
        return name;
    }
    public void setDescription(String description){
        this.description = description;
        this.transmogrify();
    }
    public String getDescription(){
        return description;
    }
    public void addCategory(TaskCategory category){
        categories.add(category);
        this.transmogrify();
    }
    public void removeCategory(TaskCategory category){
        int ind = -1;
        for(int i = 0; i<categories.size(); i++)
            if(categories.get(i)==category){
                ind = i;
                break;
            }
        categories.remove(ind);
        this.transmogrify();
    }
    public void addTag(TaskTag tag){
        tags.add(tag);
        this.transmogrify();
    }
    public void removeTag(TaskTag tag){
        int ind = -1;
        for(int i = 0; i<tags.size(); i++)
            if(tags.get(i)==tag){
                ind = i;
                break;
            }
        tags.remove(ind);
        this.transmogrify();
    }
    public long getTimeLastModified(){
        return lastModified;
    }
    private String escape(String in){
        return in.replace("\r\n", "[NEWLINE]").replace("\n", "[NEWLINE]");
    }
    @Override
    public String toString(){
        ArrayList<String> nCats = new ArrayList<String>();
        for(TaskCategory c:categories)
            nCats.add(c.name);
        ArrayList<String> nTags = new ArrayList<String>();
        for(TaskTag t:tags)
            nTags.add(t.name);
        String out = "{PROJECT:{"+name+"},{"+description+"},{"+lastModified+"},{"+timeCreated+"},{"+nCats.toString()+"},{"+names.toString()+"},{"+nTags.toString()+"}}";
        return escape(out)+"\n";
    }
    public void save(String address){
        this.transmogrify();
        StringBuilder contentSB = new StringBuilder();
        contentSB.append(this.toString());
        for(TaskTag tt:tags)
            contentSB.append(tt.toString());
        for(TaskCategory cat:categories)
            contentSB.append(cat.toString());
        for(TaskCategory cat:categories)
            for(Task t: cat.tasks)
                contentSB.append(t.toString());
        Path p = Path.of(address);
        String content = contentSB.toString();
        try {
            Files.writeString(p, content);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    //intermediate constructor
    protected Project(String name, String description, long lastModified, long timeCreated, HashSet<String> names){
        this.name = name;
        this.description=description;
        this.categories=new ArrayList<TaskCategory>();
        this.timeCreated=timeCreated;
        this.lastModified = lastModified;
        this.names = names;
        this.tags = null;
    }
    public boolean equals(Project other){
        return name.equals(other.name)&&description.equals(other.description)&&categories.equals(other.categories)&&timeCreated==other.timeCreated&&lastModified==other.lastModified&&names.equals(other.names)&&tags.equals(other.tags);
    }
}
