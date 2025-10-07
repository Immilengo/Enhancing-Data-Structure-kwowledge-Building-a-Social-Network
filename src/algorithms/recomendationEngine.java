package src.algorithms;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import src.data.socialNetwork;
import src.model.post;
import src.model.user;

public class recomendationEngine {
    //Recomenda amigos baseado em interesses em comum
    public static List<user> recomendFriends(user User, socialNetwork network){
        Map<user,Integer> compatibilityScores = new HashMap<>();
        
        for(user potencialFriend : network.getUsers().values()){
            if(!User.getId().equals(potencialFriend) && 
            !network.getFriendshipGraph().get(User.getId()).contains(potencialFriend.getId())){
                int score = calculateCompatibilityScore(User, potencialFriend,network);
                compatibilityScores.put(potencialFriend, score);
            }
        }
        //Ordena por Score de compatibilidade
        return compatibilityScores
               .entrySet()
               .stream()
               .sorted(Map.Entry.<user,Integer>comparingByValue().reversed())
               .limit(5)
               .map(Map.Entry::getKey)
               .collect(Collectors.toList());               
    }

    private static int calculateCompatibilityScore(user user1, user user2, socialNetwork network){
        int score = 0;

        //Interesses em comum
        Set<String> commonInterests = new HashSet<>(user1.getInterests());
        commonInterests.retainAll(user2.getInterests());
        score += commonInterests.size() * 5;

        return score;
    }

    // Recomenda posts baseado em interesses do usuário
    public static List<post> recommendPosts(user User, List<post> allPosts){
        return allPosts.stream()
               .filter(post -> !post.getUserId().equals(User.getId()))
               .sorted((p1,p2) -> {
                int score1 = calculatePostRelevance(p1, User);
                int score2 = calculatePostRelevance(p2, User);
                return Integer.compare(score1, score2);
               })
               .limit(10)
               .collect(Collectors.toList());
    }

    private static int calculatePostRelevance(post Post, user User){
        int relevance = Post.getLikes();

        //Posts Com tags que coincidem com interessesndo usuário
        for(String tag : Post.getTag())
            if(User.hasInterest(tag))
                relevance += 5;
        return relevance;
    }
}
