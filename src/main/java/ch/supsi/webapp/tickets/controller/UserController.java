package ch.supsi.webapp.tickets.controller;


import ch.supsi.webapp.tickets.model.Success;
import ch.supsi.webapp.tickets.model.User;
import ch.supsi.webapp.tickets.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("")
    public List<User> list(){
        return userService.findAll();
    }

    @GetMapping(value="/{username}")
    public ResponseEntity<User> get(@PathVariable String username){
        Optional<User> post = userService.getOne(username);
        return post.isPresent() ? new ResponseEntity<>(post.get(), HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("")
    public ResponseEntity<User> post(@RequestBody User user) {
        User createdUser = userService.createUser(user);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    @PutMapping("/{username}")
    public ResponseEntity<User> put(@PathVariable String username, @RequestBody User user) {
        return userService.updateUser(username, user) != null ? new ResponseEntity<>(user, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{username}")
    public ResponseEntity<Success> deleteUser(@PathVariable String username) {
        boolean removed = userService.deleteUser(username);
        if (!removed) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(Success.builder().success(true).build(), HttpStatus.OK);
    }
}

