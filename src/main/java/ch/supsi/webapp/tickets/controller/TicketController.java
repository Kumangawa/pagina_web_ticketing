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
        Optional<Ticket> post = ticketService.getOne(id);
        return post.isPresent() ? new ResponseEntity<>(post.get(), HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping(value="")
    public ResponseEntity<Ticket> post(@RequestBody Ticket ticket){
        return new ResponseEntity<>(ticketService.create(ticket), HttpStatus.CREATED);
    }

    @PutMapping(value="/{id}")
    public ResponseEntity<Ticket> put(@PathVariable int id, @RequestBody Ticket ticket){
        return ticketService.update(id, ticket) != null ? new ResponseEntity<>(ticket, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping(value="/{id}")
    public ResponseEntity<Success> delete(@PathVariable int id){
        boolean removed = ticketService.delete(id);
        if(!removed) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(Success.builder().success(true).build(), HttpStatus.OK);
    }

}


