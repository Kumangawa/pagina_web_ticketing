package ch.supsi.webapp.controller;

import ch.supsi.webapp.model.Comment;
import ch.supsi.webapp.request.Request;
import ch.supsi.webapp.service.TicketService;
import ch.supsi.webapp.service.CommentService;
import ch.supsi.webapp.dto.Success;
import ch.supsi.webapp.dto.TicketDTO;
import ch.supsi.webapp.model.Ticket;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    private TicketService service;
    private CommentService commentService;

    public TicketController(TicketService service, CommentService commentService) {
        this.service = service;
        this.commentService =commentService;
    }


    @GetMapping("")
    public List<TicketDTO> list(){
        return service.getAll().stream().map(TicketDTO::ticket2DTO).collect(Collectors.toList());
    }

    @GetMapping(value="/{id}")
    public ResponseEntity<TicketDTO> get(@PathVariable int id){
        if (!service.exists(id)) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        Ticket ticket = service.get(id);
        return ticket != null ? new ResponseEntity<>(TicketDTO.ticket2DTO(ticket), HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping(value="")
    public ResponseEntity<TicketDTO> post(@RequestBody Ticket ticket){
        ticket = service.post(ticket);
        return new ResponseEntity<>(TicketDTO.ticket2DTO(ticket), HttpStatus.CREATED);
    }

    @PutMapping(value="/{id}")
    public ResponseEntity<TicketDTO> put(@PathVariable int id, @RequestBody Ticket ticket){
        if (!service.exists(id)) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        ticket.setId(id);
        service.put(ticket);
        return new ResponseEntity<>(TicketDTO.ticket2DTO(ticket), HttpStatus.OK);
    }

    @DeleteMapping(value="/{id}")
    public ResponseEntity<Success> delete(@PathVariable int id){
        if (!service.exists(id)) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        boolean remove = service.delete(id);
        if(remove) return new ResponseEntity<>(new Success(true), HttpStatus.OK);
        else return new ResponseEntity<>(new Success(false), HttpStatus.OK);
    }

    @DeleteMapping(value = "/{ticketId}/comment/{commentId}")
    public ResponseEntity<Success> deleteComment(@PathVariable int ticketId,@PathVariable int commentId){
        checkTicketExists(ticketId);
        Optional<Comment> comment = this.commentService.getById(commentId);
        if(comment.isEmpty()) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Comment not found");
        this.service.removeComment(this.service.get(ticketId),comment.get());
        this.commentService.deleteComment(comment.get());
        return new ResponseEntity<>(new Success(true), HttpStatus.OK);
    }

    @PatchMapping(value="/{ticketId}/updateField")
    public ResponseEntity<Success> updateField(@PathVariable int ticketId, @RequestBody Request request){
        checkTicketExists(ticketId);
        try {
            this.service.updateFieldValue(this.service.get(ticketId), request.getFieldName(), request.getValue());
        } catch (NoSuchFieldException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Field not found");
        } catch (IllegalAccessException e) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Field not accessible");
        }

        return new ResponseEntity<>(new Success(true), HttpStatus.OK);
    }

    private void checkTicketExists(int id){
        if (!service.exists(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource not found");
    }



}

