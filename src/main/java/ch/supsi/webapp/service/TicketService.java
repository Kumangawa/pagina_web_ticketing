package ch.supsi.webapp.service;

import ch.supsi.webapp.model.*;
import ch.supsi.webapp.repository.CommentRepository;
import ch.supsi.webapp.repository.RoleRepository;
import ch.supsi.webapp.repository.TicketRepository;
import ch.supsi.webapp.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.util.Date;
import java.util.List;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final CommentRepository commentRepository;
    private PasswordEncoder encoder = new BCryptPasswordEncoder();

    public TicketService(TicketRepository ticketRepository, UserRepository userRepository, RoleRepository roleRepository, CommentRepository commentRepository) {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.commentRepository = commentRepository;
    }

    @PostConstruct
    public void init() {
        if(roleRepository.findAll().size() == 0) {
            Role roleAdmin = new Role("ROLE_ADMIN");
            Role roleUser = new Role("ROLE_USER");
            roleRepository.save(roleAdmin);
            roleRepository.save(roleUser);
        }

        if(userRepository.findAll().isEmpty()) {
            User admin = new User("admin", encoder.encode("admin"), "Amministratore", "Unico", roleRepository.getReferenceById("ROLE_ADMIN"));
            userRepository.save(admin);
        }

        if(ticketRepository.findAll().isEmpty()) {
            Ticket ticket = new Ticket();
            ticket.setAuthor(userRepository.getReferenceById("admin"));
            ticket.setStatus(Status.OPEN);
            ticket.setTitle("Login non funziona");
            ticket.setDescription("Da ieri sera non riesco più a loggarmi");
            ticket.setType(Type.BUG);
            ticket.setDate(new Date());
            post(ticket);
            ticket = new Ticket();
            ticket.setAuthor(userRepository.getReferenceById("admin"));
            ticket.setStatus(Status.OPEN);
            ticket.setTitle("Schermata bianca");
            ticket.setDescription("Quando apro l'applicativo ho una schermata bianca");
            ticket.setType(Type.BUG);
            ticket.setDate(new Date());
            post(ticket);
        }
    }

    public List<Ticket> getAll(){
        return ticketRepository.findAll();
    }

    public Ticket get(int id){
        return ticketRepository.findById(id).get();
    }

    public Ticket post(Ticket ticket){
        ticket.setStatus(Status.OPEN);
        ticket.setDate(new Date());
        return ticketRepository.save(ticket);
    }

    public Ticket put(Ticket ticket) {
        return ticketRepository.save(ticket);
    }

    public boolean exists(int id) {
        return ticketRepository.existsById(id);
    }

    public boolean delete(int id){
        ticketRepository.deleteById(id);
        return !ticketRepository.existsById(id);
    }

    public User findUserByUsername(String username) {
        return userRepository.findUserByUsername(username);
    }

    public void postUser(User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        user.setRole(roleRepository.findById("ROLE_USER").get());
        userRepository.save(user);
    }

    public void addNewComment(Ticket ticket, Comment newComment){
        Comment addedComment = this.commentRepository.save(newComment);
        ticket.getComments().add(addedComment);
        this.ticketRepository.save(ticket);
    }

    public void removeComment(Ticket ticket,Comment comment){
        ticket.getComments().remove(comment);
        this.ticketRepository.save(ticket);
    }

    public List<Ticket> list(String search) {
        return ticketRepository.findTop5ByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCaseOrderByDateDesc(search, search);
    }

    public void updateFieldValue(Ticket ticket, String fieldName,String fieldValue) throws NoSuchFieldException, IllegalAccessException {
        Field field = Ticket.class.getDeclaredField(fieldName);
        field.setAccessible(true);
        field.set(ticket, fieldValue);
        this.ticketRepository.save(ticket);
    }


}

