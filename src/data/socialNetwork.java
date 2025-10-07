package src.data;

import java.nio.channels.AcceptPendingException;
import java.security.MessageDigest;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;
import java.util.TreeSet;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import src.model.user;
import src.algorithms.HashBasedTable;
import src.model.friendship;
import src.model.notification;
import src.model.post;

public class socialNetwork {
    //Map: Id -> user (acesso rápido por id)
    private Map<String, user> users;

    //Table: user -> Friend -> Friendship (relacionamento muitos-pra-muitos)
    private Table<String,String, friendship> friendship;

    //List: Post mantém ordem de inserção
    private List<post> posts;
    
    //Set: tags únicas para categorização
    private Set<String> allTags;

    //Graph: Representação de amizades para algoritmos
    private Map<String, Set<String>> friendshipGraph;

    //Tree: Usuário Ordenados por popularidade
    private TreeSet<user> userByPopularity;

    //Stack: Notifications recents
    private Deque<notification> notifications;

    //Queue: Solicitations de amizade pendentes
    private Queue<friendship> pendeingFriendships;

    public socialNetwork(){
        this.users = new HashMap<>();
        this.friendship = new HashBasedTable<>();
        this.posts = new ArrayList<>();
        this.allTags = new HashSet<>();
        this.friendshipGraph = new HashMap<>();
        this.userByPopularity = new TreeSet<>();
        this.notifications = new ArrayDeque();
        this.pendeingFriendships = new LinkedList<>();
    }

    //==== Operações de usuario ====
    public void addUser(user user1){
        users.put(user1.getId(), user1);
        friendshipGraph.put(user1.getId(), new HashSet<>());
        userByPopularity.add(user1);
        
        addNotification(new notification());

    }
    public user getUser(String userId){
        return users.get(userId);
    }

    //==== Operações de Amizade ====
    public void addFriendship(String user1Id, String user2Id){
        friendship Friendship = new friendship(user1Id,user2Id);

        //Table : armazena relação bidirecional
        friendship.put(user1Id, user2Id, Friendship);
        friendship.put(user2Id, user1Id, Friendship);

        //Graph: atualiza representação
        friendshipGraph.get(user1Id).add(user2Id);
        friendshipGraph.get(user2Id).add(user1Id);

        //Queue: Processa solicitação
        pendeingFriendships.offer(Friendship);

        updatePopularityScores();
    }

    //==== Operações de Postagem ====
    public void addPost(post Post){
        //List mantém a ordem cronológica
        posts.add(Post);

        //Set: Coleta tags únicas
        Post.getTag().forEach(allTags::add);

        //Método para add nova notificação
    }

    public List<post> getPostsByUser(String userId){
        //List filter: posts de um usuário específico
        return posts.stream()
                   .filter(n -> n.getUserId().equals(userId))
                   .collect(Collectors.toList());
    }

    //=== Sistema de Notificações ===

    public void addNotification(notification Notification){
        //Stack: LIFO para notificações recentes
        notifications.push(Notification);
        if(notifications.size() > 10){
            Deque<notification> temp = new ArrayDeque<>();
            for(int i = 0; i < 10; i++)
                temp.push(notifications.pop());
            notifications.clear();
            while(!temp.isEmpty())
                notifications.push(temp.pop());
        }

    }
    public List<notification> getReceNotifications(){
        return new ArrayList<>(notifications);
    }

    // === Atualização de Popularidade ====
    private void updatePopularityScores(){
        for(user User : users.values())
        {
            int score = friendshipGraph.get(User.getId()).size() +
                        getPostsByUser(User.getId())
                        .stream()
                        .mapToInt(post::getLikes)
                        .sum();
            userByPopularity.remove(User);
            User.setPopularity(score);
            userByPopularity.add(User);
        }
    }

    // === Getters para acesso externo ===
    public Map<String, user> getUsers(){return users;}
    public Hashtable<String,friendship> getFriendships(){return friendship;}
    public List<post> gePosts(){return posts;}
    public Set<String> getAllTags(){return allTags;}
    public Map<String,Set<String>> getFriendshipGraph(){return friendshipGraph;}
    public TreeSet<user> getUserByPopularity(){return userByPopularity;}
    public Queue<friendship> getPendingFriendships(){return pendeingFriendships;}

}

