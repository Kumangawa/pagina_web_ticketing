package ch.supsi.webapp.tickets.controller;


import ch.supsi.webapp.tickets.model.Success;
import ch.supsi.webapp.tickets.model.Ticket;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
public class TicketController {
    private List<Ticket> tickets = new ArrayList<>();

    private Ticket findOne(String id){
        Optional<Ticket> ticket = tickets.stream().filter(t -> t.getId().equals(id)).findFirst();
        return ticket.orElse(null);
    }

    @RequestMapping(value="/tickets", method= RequestMethod.GET)
    public List<Ticket> get() {
        return tickets;
    }

    @RequestMapping(value="/tickets/{id}", method= RequestMethod.GET)
    public ResponseEntity<Ticket> getSingle(@PathVariable String id) {
        Ticket ticket = findOne(id);
        if (ticket != null){
            return new ResponseEntity<Ticket>(ticket, HttpStatus.OK);
        } else {
            return new ResponseEntity<Ticket>((Ticket) null, HttpStatus.NOT_FOUND);
        }
    }

    @RequestMapping(value="/tickets", method = RequestMethod.POST)
    public ResponseEntity<Ticket> post(@RequestBody Ticket ticket){
        ticket.setId(UUID.randomUUID().toString());
        tickets.add(ticket);
        return new ResponseEntity<Ticket>(ticket, HttpStatus.valueOf(201));
    }

    @RequestMapping(value="/tickets/{id}", method= RequestMethod.DELETE)
    public ResponseEntity<Success> delete(@PathVariable String id)  {
        Success success = new Success();
        Ticket ticket = findOne(id);
        if (ticket != null){
            tickets.remove(ticket);
            success.setSuccess("true");
            return new ResponseEntity<Success>(success, HttpStatus.OK);
        } else {
            success.setSuccess("false");
            return new ResponseEntity<Success>(success, HttpStatus.NOT_FOUND);
        }
    }

    @RequestMapping(value="/tickets/{id}", method = RequestMethod.PUT)
    public ResponseEntity<Ticket> put(@PathVariable String id, @RequestBody Ticket ticket){
        Ticket ticketTmp = findOne(id);
        if (ticketTmp != null){
            ticket.setId(ticketTmp.getId());
            tickets.remove(ticketTmp);
            tickets.add(ticket);
            return new ResponseEntity<Ticket>(ticket, HttpStatus.OK);
        } else {
            return new ResponseEntity<Ticket>((Ticket) null, HttpStatus.NOT_FOUND);
        }
    }

}
