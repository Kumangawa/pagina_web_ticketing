package ch.supsi.webapp.tickets.service;

import ch.supsi.webapp.tickets.model.User;
import ch.supsi.webapp.tickets.repository.UserRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<User> findAll(){
        return userRepository.findAll();
    }

    public Optional<User> getOne(@PathVariable String username){
        return userRepository.findById(username);
    }

    public User createUser(User user) {
        // Puoi aggiungere qui la logica per validare l'utente se necessario
        return userRepository.save(user);
    }

    public User updateUser(String username, User updatedUser) {
        Optional<User> existingUser = userRepository.findById(username);
        if (existingUser.isPresent()){
            User dbUser = existingUser.get();
            BeanUtils.copyProperties(updatedUser, dbUser, "id");
            return userRepository.save(dbUser);
        }
        return null;
    }

    public boolean deleteUser(String username) {
        if (userRepository.existsById(username)){
            userRepository.deleteById(username);
            return true;
        }
        return false;
    }
}


