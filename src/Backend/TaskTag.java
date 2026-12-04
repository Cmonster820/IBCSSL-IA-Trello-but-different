package Backend;
import java.util.*;
public class TaskTag implements Comparable<TaskTag> {
    protected String name;
    private int color; //hex code

    public TaskTag(String name, int color){
        this.name = name;
        this.color = color;
    }
    public String getName(){
        return name;
    }
    public void rename(String name){
        this.name = name;
    }
    public void changeColor(int color){
        this.color = color;
    }
    public int getColor(){
        return color;
    }
    @Override
    public int compareTo(TaskTag other){
        return name.compareTo(other.name);
    }
    private String escape(String in){
        return in.replace("\r\n", "[NEWLINE]").replace("\n", "[NEWLINE]");
    }
    @Override
    public String toString(){
        return escape("{TAG:{"+name+"},{"+color+"}}")+"\n";
    }
}
