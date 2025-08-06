package com.feelgoodink.feelgoodink.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.feelgoodink.feelgoodink.dto.UserDTO;
import com.feelgoodink.feelgoodink.model.User;
import com.feelgoodink.feelgoodink.security.JwtUtil;

@Service
public class UserService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private MongoOperations mongoOperations;

    @Autowired
    private JwtUtil jwtUtil;

    public User createUser(User user) {

        String encryptedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encryptedPassword);
        return mongoOperations.insert(user);

    }

    public UserDTO login(String email, String password) {
        Query query = new Query();

        query.addCriteria(Criteria.where("email").is(email));
        User user = mongoOperations.findOne(query, User.class);

        if (user != null && passwordEncoder.matches(password, user.getPassword())) {
            String token = jwtUtil.generateToken(user.getId());
            return new UserDTO(user.getId(), user.getEmail(), user.getBooking(), token);
        }
        return null;
    }

    public User findCategoryById(String id) {
        Query query = new Query();
        query.addCriteria(Criteria.where("_id").is(id));
        return mongoOperations.findOne(query, User.class);
    }

}
