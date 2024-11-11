package ch.supsi.webapp.service;

import ch.supsi.webapp.model.Ticket;
import ch.supsi.webapp.model.Status;
import ch.supsi.webapp.model.Type;
import ch.supsi.webapp.model.User;
import ch.supsi.webapp.repository.TicketRepository;
import ch.supsi.webapp.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;

    public TicketService(TicketRepository ticketRepository, UserRepository userRepository) {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
    }

    @PostConstruct
    public void init() {
        if(userRepository.findAll().size() == 0) {
            User admin = new User("admin");
            userRepository.save(admin);
        }

        if(ticketRepository.findAll().size() == 0) {
            Ticket ticket = new Ticket();
            ticket.setAuthor(userRepository.findById("admin").get());
            ticket.setStatus(Status.OPEN);
            ticket.setTitle("Login non funziona");
            ticket.setDescription("Da ieri sera non riesco più a loggarmi");
            ticket.setType(Type.BUG);
            ticket.setDate(new Date());
            post(ticket);
            ticket = new Ticket();
            ticket.setAuthor(userRepository.findById("admin").get());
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
        if(ticketRepository.existsById(id)){
            return false;
        }
        return true;
    }

    public List<Ticket> findLast5ByStatus(Status ticketStatus){
        return ticketRepository.findTop5ByStatusOrderByDateDesc(ticketStatus);
    }

    public List<User> getUsers() {
        return userRepository.findAll();
    }
}
