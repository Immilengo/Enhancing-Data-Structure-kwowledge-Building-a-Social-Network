package src.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class post {
    private String id;
    private String userId;
    private String content;
    private LocalDateTime timeStamp;
    private List<String> tags;
    private int likes;
    private PriorityQueue<String> recentLikers; /* Heap para últimos curtidores */

    public post(String id, String userId, String content){
        this.id = id;
        this.userId = userId;
        this.content = content;
        this.timeStamp = LocalDateTime.now();
        this.tags = new ArrayList<>();
        this.likes = 0;
        this.recentLikers = new PriorityQueue<>(
            (a,b) -> Integer.compare(b.length(),a.length()) /* Heap máximo baseado no length */
        );
    }

    public void addTag(String tag){ tags.add(tag.toLowerCase());}
    public void addLike(String userName){
        likes++;
        recentLikers.offer(userName);
        if (recentLikers.size() > 5)
            recentLikers.poll(); // Mantém apenas os 5 últimos
    }

    public List<String> getRecentLikers(){return new ArrayList<>(recentLikers);}
    public String getId(){return this.id;}
    public String getUserId(){return this.userId;}
    public String getContent(){return this.content;}
    public LocalDateTime getTimeStamp(){return this.timeStamp;}
    public List<String> getTag(){return this.tags;}
    public int getLikes(){return this.likes;}

    public void setRecentLikers (String username){
        recentLikers.offer(username);
        if(recentLikers.size() > 5)
            recentLikers.poll();}
    public void setId (String id){this.id = id;}
    public void setUserId (String userId){this.userId = userId;}
    public void setContent (String content){ this.content = content;}
    public void setTimeStamp (LocalDateTime timeStamp){ this.timeStamp = timeStamp;}
    public void setTag (String tag){this.tags.add(tag);}
    public void setLikes (String username){
        this.likes++;
        setRecentLikers(username);
    }
}
