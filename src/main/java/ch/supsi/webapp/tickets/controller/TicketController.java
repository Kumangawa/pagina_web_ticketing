package ch.supsi.webapp.tickets.controller;


import ch.supsi.webapp.tickets.model.Success;
import ch.supsi.webapp.tickets.model.Ticket;
import ch.supsi.webapp.tickets.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @GetMapping("")
    public List<Ticket> list(){
        return ticketService.findAll();
    }

    @GetMapping(value="/{id}")
    public ResponseEntity<Ticket> get(@PathVariable int id){
        if (!ticketService.exists(id)) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        Ticket ticket = ticketService.getOne(id);
        return ticket != null ? new ResponseEntity<>(ticket, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping(value="")
    public ResponseEntity<Ticket> post(@RequestBody Ticket ticket){
        return new ResponseEntity<>(ticketService.create(ticket), HttpStatus.CREATED);
    }

    @PutMapping(value="/{id}")
    public ResponseEntity<Ticket> put(@PathVariable int id, @RequestBody Ticket ticket){
        if (!ticketService.exists(id)) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        ticket.setId(id);
        return new ResponseEntity<>(ticketService.put(ticket), HttpStatus.OK);

    }

    @DeleteMapping(value="/{id}")
    public ResponseEntity<Success> delete(@PathVariable int id){
        if (!ticketService.exists(id)) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        boolean remove = ticketService.delete(id);
        if(remove) return new ResponseEntity<>(new Success(true), HttpStatus.OK);
        else return new ResponseEntity<>(new Success(false), HttpStatus.OK);

    }


}


