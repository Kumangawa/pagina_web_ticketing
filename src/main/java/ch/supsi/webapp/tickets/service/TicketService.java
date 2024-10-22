package ch.supsi.webapp.tickets.service;


import ch.supsi.webapp.tickets.model.Ticket;
import ch.supsi.webapp.tickets.model.User;
import ch.supsi.webapp.tickets.repository.TicketRepository;
import ch.supsi.webapp.tickets.repository.UserRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;
import java.util.Random;

import static ch.supsi.webapp.tickets.model.Status.OPEN;

@Service
public class TicketService {
    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Ticket> findAll() {
        return ticketRepository.findAll();
    }

    public Ticket getOne(@PathVariable int id) {
        return ticketRepository.findById(id).get();
    }

    public Ticket create(Ticket ticket) {
        ticket.setStatus(OPEN);
        User user = new User("Kumangawa");

        if (userRepository.existsById("Kumangawa")){
            user = userRepository.getReferenceById("Kumangawa");
        } else {
            user.setFirstName("Samuele");
            user.setLastName("Saporito");
            userRepository.save(user);
        }
        ticket.setAuthor(user);
        return ticketRepository.save(ticket);
    }

    public Ticket put(Ticket ticket) {
        return ticketRepository.save(ticket);
    }


    public boolean exists(int id) {
        return ticketRepository.existsById(id);
    }

    public boolean delete(int id) {
        ticketRepository.deleteById(id);
        return !ticketRepository.existsById(id);
    }

}
