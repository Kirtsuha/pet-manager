package net.baradavka.petmanagement.repository;

import net.baradavka.petmanagement.domain.User;
import org.springframework.stereotype.Service;

import java.util.HashMap;

@Service
public class UserRepository {
    private final HashMap<Long, User> userMap = new HashMap<>();
    private long idCounter = 0L;

    public User saveUser(User user) {
        idCounter++;
        user.setId(idCounter);
        userMap.put(user.getId(), user);
        return user;
    }

    public boolean notExist(Long id) {
        return !userMap.containsKey(id);
    }

    public User updateUser(Long id, User user) {
        user.setId(id);
        user.setPetsId(userMap.get(id).getPetsId());
        userMap.put(user.getId(), user);
        return user;
    }

    public User delete(Long id) {
        return userMap.remove(id);
    }

    public User read(Long id) {
        return userMap.get(id);
    }
}
