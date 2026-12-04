package Backend;
import java.util.*;

public class Task implements Comparable<Task> {
    protected String name;
    private String description;
    protected ArrayList<Task> dependencies;
    private int estimatedTime; //hours
    private ArrayList<TaskTag> tags;
    protected TaskCategory category;
    
    public Task(String name, String description, ArrayList<Task> dependencies, int estimatedTime, ArrayList<TaskTag> tags, TaskCategory category) {
        this.name = name;
        this.description = description;
        this.dependencies = dependencies;
        this.estimatedTime = estimatedTime;
        this.tags = tags;
        this.category = category;
    }
    public Task(String name, String description, ArrayList<Task> dependencies, int estimatedTime, TaskCategory category){
        this.name = name;
        this.description = description;
        this.dependencies = dependencies;
        this.estimatedTime = estimatedTime;
        this.tags = new ArrayList<TaskTag>();
        this.category = category;
    }
    public Task(String name, String description, ArrayList<Task> dependencies, ArrayList<TaskTag> tags, TaskCategory category){
        this.name = name;
        this.description = description;
        this.dependencies = dependencies;
        this.estimatedTime = -1;
        this.tags = tags;
        this.category = category;
    }
    public Task(String name, String description, int estimatedTime, ArrayList<TaskTag> tags, TaskCategory category) {
        this.name = name;
        this.description = description;
        this.dependencies = new ArrayList<Task>();
        this.estimatedTime = estimatedTime;
        this.tags = tags;
        this.category = category;
    }
    public Task(String name, String description, ArrayList<Task> dependencies, TaskCategory category, Boolean t) { //bool is to fix erasure issue w/ above
        this.name = name;
        this.description = description;
        this.dependencies = dependencies;
        this.estimatedTime = -1;
        this.tags = new ArrayList<TaskTag>();
        this.category = category;
    }
    public Task(String name, String description, int estimatedTime, TaskCategory category){
        this.name = name;
        this.description = description;
        this.dependencies = new ArrayList<Task>();
        this.estimatedTime = estimatedTime;
        this.tags = new ArrayList<TaskTag>();
        this.category = category;
    }
    public Task(String name, String description, ArrayList<TaskTag> tags, TaskCategory category){
        this.name = name;
        this.description = description;
        this.dependencies = new ArrayList<Task>();
        this.estimatedTime = -1;
        this.tags = tags;
        this.category = category;
    }
    public Task(String name, String description, TaskCategory category){
        this.name = name;
        this.description = description;
        this.dependencies = new ArrayList<Task>();
        this.estimatedTime = -1;
        this.tags = new ArrayList<TaskTag>();
        this.category = category;
    }
    public void rename(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public void setDescription(String description){
        this.description=description;
    }
    public String getDescription(){
        return description;
    }
    public void setTime(int time){
        estimatedTime = time;
    }
    public int getTime(){
        return estimatedTime;
    }
    public void addTag(TaskTag tag){
        tags.add(tag);
        tags.sort(null);
    }
    public void removeTag(int ind){
        tags.remove(ind);
    }
    public void removeTag(TaskTag tag){
        tags.remove(tag);
    }
    public ArrayList<TaskTag> getTags(){
        return tags;
    }
    public void setCategory(TaskCategory category){
        this.category=category;
    }
    public TaskCategory getCategory(){
        return category;
    }
    @Override
    public int compareTo(Task other){
        return estimatedTime<other.estimatedTime?-1:estimatedTime>other.estimatedTime?1:0;
    }
    private String escape(String in){
        return in.replace("\r\n", "[NEWLINE]").replace("\n", "[NEWLINE]");
    }
    @Override
    public String toString(){
        ArrayList<String> ndependencies = new ArrayList<String>();
        for(Task t:dependencies)
            ndependencies.add(t.name);
        ArrayList<String> nTags = new ArrayList<String>();
        for(TaskTag t:tags)
            nTags.add(t.name);
        String out = "{TASK:{"+name+"},{"+description+"},{"+estimatedTime+"},{"+category.name+"},{"+ndependencies.toString()+"},{"+nTags.toString()+"}}";
        return escape(out)+"\n";
    }
    protected Task(String name){
        this.name = name;
        description = null;
        dependencies = null;
        estimatedTime = 0;
        tags = null;
        category = null;
    }
}
