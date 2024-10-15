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

    private Random randomGenerator = new Random();

    public List<Ticket> findAll() {
        return ticketRepository.findAll();
    }

    public Optional<Ticket> getOne(@PathVariable int id) {
        return ticketRepository.findById(id);
    }

    public Ticket create(Ticket ticket) {
        ticket.setStatus(OPEN);
        User user = new User();
        user.setUsername("Kumangawa");

        if (userRepository.existsById("Kumangawa")){
            user = userRepository.getReferenceById("Kumangawa");
        } else {
            user.setFirstName("Samuele");
            user.setLastName("Saporito");
            userRepository.save(user);
        }


        ticket.setId(randomGenerator.nextInt(100000)); // voglio sempre un numero random
        ticket.setUser(user);
        return ticketRepository.save(ticket);
    }

    public Ticket update(int id, Ticket ticket){
        if (ticketRepository.existsById(id)){
            Ticket dbTicket = ticketRepository.getReferenceById(id);
            BeanUtils.copyProperties(ticket, dbTicket, "id");
            return ticketRepository.save(dbTicket);
        }
        return null;
    }

    public boolean delete(int id) {
        if (ticketRepository.existsById(id)){
            ticketRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
