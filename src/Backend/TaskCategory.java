package Backend;

import java.util.*;
public class TaskCategory {
    protected String name;
    protected ArrayList<Task> tasks;
    private final Project p;

    public TaskCategory(String name, ArrayList<Task> tasks, Project p){
        this.name = name;
        this.tasks = tasks;
        this.p=p;
    }
    public TaskCategory(String name, Project p){
        this.name = name;
        this.p=p;
        this.tasks = new ArrayList<Task>();
    }
    public void rename(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public void removeTask(Task task){
        tasks.remove(task);
    }
    public void removeTask(int ind){
        tasks.remove(ind);
    }
    public void addTask(Task task){
        tasks.add(task);
    }
    private String escape(String in) {return in.replace("\r\n", "[NEWLINE]").replace("\n", "[NEWLINE]");}
    @Override
    public String toString(){
        //ArrayList<String> nTasks = new ArrayList<String>();
        //for(Task t:tasks)
        //    nTasks.add(t.name);
        return escape("{CATEGORY:{"+name+"}}")+"\n";
    }
}
