package net.engineeringdigest.journalApp.repository;

//What happens with mongo db runtime injection is that we use a syntax that is to be known like findByUsername so that
// mongo can automatically inject queries at runtime. For complex queries we cant use this syntax otherwisee the code
// wont work. So for that reason we use "criteria" to inject queries.

import net.engineeringdigest.journalApp.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.util.List;

public class UserRepositoryImpl {

    @Autowired
    private MongoTemplate mongoTemplate;

    public List<User> getUserForSA(){
        Query query = new Query();
        query.addCriteria(Criteria.where("email").regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Z|a-z]{2,6}$"));
        query.addCriteria(Criteria.where("sentimentalAnalysis").is("true"));
        //For OR
//        Criteria criteria = new Criteria();
//        query.addCriteria(criteria.orOperator(
//                Criteria.where("email").regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Z|a-z]{2,6}$"),
//                Criteria.where("sentimentalAnalysis").is("true")));

        // For array input or list
//        query.addCriteria(Criteria.where("roles").in("USER", "ADMIN"));

        List<User> users = mongoTemplate.find(query, User.class);
        return users;
    }
}
