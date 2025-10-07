package src.model;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;


public class user  implements Comparable<user>{
    private String id;
    private String userName;
    private String email;
    private LocalDateTime registrationDate;
    private Set<String> interests;
    private int popularityScore;

    public user(String id, String userName, String email){
        this.id = id;
        this.userName = userName;
        this.email = email;
        this.registrationDate = LocalDateTime.now();
        this.interests = new HashSet<>();
        this.popularityScore = 0;
    }

    public String getId(){return this.id;}
    public String getUserName(){return this.userName;}
    public String getEmail(){return this.email;}
    public LocalDateTime getRegistrationDateTime(){return this.registrationDate;}
    public Set<String> getInterests(){return this.interests;}
    public int getPopularity(){return this.popularityScore;}

    public void setId(String id){this.id = id;}
    public void setUserName(String userName){this.userName = userName;}
    public void setEmail(String email){this.email = email;}
    public void setRegistrationDateTime(LocalDateTime registrationDateTime){this.registrationDate = registrationDateTime;}
    public void setInterests(Set<String> interests){this.interests = interests;}
    public void setPopularity(int popularity){this.popularityScore = popularity;}

    public void addInterest(String interest){
        interests.add(interest);
    }
    public boolean hasInterest(String interest){
        return interests.contains(interest);
    }

    @Override
    public int compareTo(user otheUser){
        return Integer.compare(otheUser.popularityScore, this.popularityScore);
    }
    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        user use = (user) o;
        return Objects.equals(id,use.id);
    }
    @Override
    public int hashCode(){
        return Objects.hash(id);
    }
    @Override
    public String toString(){
        return String.format("User{id = '%s',username = '%s', interest = '%s', popularity = %d}",
        id, userName, interests, popularityScore);
    }
}
