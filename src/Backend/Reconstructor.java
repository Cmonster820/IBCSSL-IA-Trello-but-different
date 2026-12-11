package Backend;

import java.util.*;
import java.io.*;
import java.nio.file.*;
public class Reconstructor {
    private ArrayList<String> fileLines;
    private HashMap<String, TaskCategory> cats;
    private HashMap<String, TaskTag> tags;
    private HashMap<String, Task> tasks;
    private Project project;
    private int lastItemEnd;

    public Reconstructor(Path p) throws IOException {
        this.fileLines = (ArrayList<String>) Files.readAllLines(p);
        cats = new HashMap<String, TaskCategory>();
        tags = new HashMap<String, TaskTag>();
        tasks = new HashMap<String, Task>();
        project = null;
    }

    public Project reconstruct(){
        unEscape();
        scanProject();
        scanTags();
        scanCategories();
        scanTasks();
        linkTasks();
        return this.project;
    }

    private void unEscape(){
        for(String line: fileLines)
            line.replace("[NEWLINE]","\n");
    }
    //note to self: Project is always 1st line of file
    private void scanProject(){
        String PLine = fileLines.remove(0);
        String name = PLine.substring(9,PLine.indexOf("}"));
        PLine = PLine.substring(PLine.indexOf("},{")+3);
        String description = PLine.substring(0,PLine.indexOf("}"));
        PLine = PLine.substring(PLine.indexOf("},{")+3);
        long lastModified = Long.parseLong(PLine.substring(0,PLine.indexOf("}")));
        PLine = PLine.substring(PLine.indexOf("},{")+3);
        long timeCreated = Long.parseLong(PLine.substring(0,PLine.indexOf("}")));
        PLine = PLine.substring(PLine.indexOf("},{[")+4);
        ArrayList<String> nCats = (ArrayList<String>) Arrays.asList(PLine.substring(0,PLine.indexOf("]}")).split(","));
        PLine = PLine.substring(PLine.indexOf("]},{[")+5);
        for(String nCat: nCats)
            cats.put(nCat,null);
        HashSet<String> names = new HashSet<String>();
        ArrayList<String> namesL = (ArrayList<String>) Arrays.asList(PLine.substring(0,PLine.indexOf("]},{[")).split(","));
        PLine = PLine.substring(PLine.indexOf("]},{[")+5,PLine.indexOf("]}}"));
        for(String n:namesL)
            names.add(n);
        project = new Project(name,description,lastModified,timeCreated,names);
    }

    private void scanTags(){
        ArrayList<String> tagsList = new ArrayList<String>();
        while(fileLines.get(0).substring(0,5).equals("{TAG:"))
            tagsList.add(fileLines.remove(0));
        for(String item:tagsList){
            item = item.substring(6);
            String name = item.substring(0,item.indexOf("},{"));
            item = item.substring(item.indexOf("},{")+3);
            int color = Integer.parseInt(item.substring(0,item.indexOf("}}")));
            TaskTag t = new TaskTag(name, color);
            tags.put(t.name, t);
        }
        project.tags = new ArrayList<TaskTag>(tags.values());
    }

    private void scanCategories(){
        ArrayList<String> catsList = new ArrayList<String>();
        while(fileLines.get(0).contains("{CATEGORY:{"))
            catsList.add(fileLines.remove(0));
        for(String item:catsList){
            item = item.substring(11);
            String name = item.substring(0,item.indexOf("}"));
            TaskCategory cat = new TaskCategory(name,project);
            cats.put(cat.name,cat);
            project.categories.add(cat);
        }
    }

    private void scanTasks(){
        ArrayList<String> tasksList = new ArrayList<String>();
        while(fileLines.get(0).contains("{TAG:{"))
            tasksList.add(fileLines.remove(0));
        for(String item:tasksList){
            item = item.substring(6);
            String name = item.substring(0,item.indexOf("},{"));
            item = item.substring(item.indexOf("},{")+3);
            String description = item.substring(0,item.indexOf("},{"));
            item = item.substring(item.indexOf("},{")+3);
            int estimatedTime = Integer.parseInt(item.substring(0,item.indexOf("},{")));
            item = item.substring(item.indexOf("},{")+3);
            String nCat = item.substring(0,item.indexOf("},{["));
            item = item.substring(item.indexOf("},{[")+4);
            ArrayList<String> depList = (ArrayList<String>) Arrays.asList(item.substring(0,item.indexOf("]},{[")).split(","));
            item = item.substring(item.indexOf("]},{[")+5);
            ArrayList<String> nTags = (ArrayList<String>) Arrays.asList(item.substring(0,item.indexOf("]}}")).split(","));
            ArrayList<TaskTag> taskTags = new ArrayList<TaskTag>();
            for(String n:nTags)
                taskTags.add(tags.get(n));
            ArrayList<Task> dummyDepList = new ArrayList<Task>();
            for(String n:depList)
                dummyDepList.add(tasks.get(n)==null?new Task(n):tasks.get(n));
            Task t = new Task(name, description, dummyDepList, estimatedTime, taskTags, cats.get(nCat));
            tasks.put(name,t);
            cats.get(nCat).addTask(t);
        }
    }
    
    private void linkTasks(){
        for(Task t:tasks.values())
            for(int i = 0; i<t.dependencies.size(); i++)
                if(t.dependencies.get(i).category==null)
                    t.dependencies.set(i,tasks.get(t.dependencies.get(i)));
    }
}
