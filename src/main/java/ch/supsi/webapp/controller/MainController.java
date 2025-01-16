package ch.supsi.webapp.controller;

import ch.supsi.webapp.dto.TicketDTO;
import ch.supsi.webapp.model.Attachment;
import ch.supsi.webapp.model.Comment;
import ch.supsi.webapp.model.Ticket;
import ch.supsi.webapp.service.TicketService;
import ch.supsi.webapp.service.CommentService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Controller
public class MainController {

    private TicketService ticketService;
    private CommentService commentService;

    public MainController(TicketService service, CommentService commentService) {
        this.ticketService = service;
        this.commentService = commentService;
    }

    @ModelAttribute("servletPath")
    public String contextPath(final HttpServletRequest request) {
        return request.getServletPath();
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("tickets", ticketService.getAll());
        return "index-card";
    }

    @GetMapping("/home-table")
    public String grid(Model model){
        model.addAttribute("tickets", ticketService.getAll());
        return "index";
    }

    @GetMapping("/ticket/{id}")
    public String detail(@PathVariable int id, Model model) {
        checkTicketExists(id);
        model.addAttribute("ticket", ticketService.get(id));
        return "detail";
    }

    @GetMapping("/ticket/new")
    public String newPost(Model model){
        model.addAttribute("ticket", new Ticket());
        model.addAttribute("isNew", true);
        return "edit";
    }

    @PostMapping("/ticket/new")
    public String post(Ticket ticket, @RequestParam("file") MultipartFile file) throws IOException {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        ticket.setAuthor(ticketService.findUserByUsername(user.getUsername()));
        setAttachment(ticket, file);
        ticket = ticketService.post(ticket);
        return "redirect:/ticket/"+ticket.getId();
    }

    private static void setAttachment(Ticket ticket, MultipartFile attachment) throws IOException {
        if(!attachment.isEmpty()) {
            ticket.setAttachment(Attachment.builder()
                    .bytes(attachment.getBytes())
                    .name(attachment.getOriginalFilename())
                    .contentType(attachment.getContentType())
                    .size(attachment.getSize())
                    .build()
            );
        }
    }

    @GetMapping("/ticket/{id}/edit")
    public String edit(@PathVariable int id, Model model){
        checkTicketExists(id);
        Ticket ticket = ticketService.get(id);
        model.addAttribute("ticket", ticket);
        model.addAttribute("isNew", false);
        return "edit";
    }

    @PostMapping("/ticket/{id}/edit")
    public String put(@PathVariable int id, Ticket updatedTicket,  @RequestParam("file") MultipartFile file) throws IOException {
        Ticket ticket = ticketService.get(id);
        ticket.setType(updatedTicket.getType());
        ticket.setAuthor(updatedTicket.getAuthor());
        ticket.setTitle(updatedTicket.getTitle());
        ticket.setStatus(updatedTicket.getStatus());
        ticket.setDescription(updatedTicket.getDescription());
        setAttachment(ticket, file);
        ticketService.put(ticket);
        return "redirect:/ticket/{id}";
    }

    @GetMapping(value = "/ticket/{id}/delete")
    public String detail(@PathVariable int id){
        ticketService.delete(id);
        return "redirect:/";
    }

    @GetMapping(value = "/ticket/{id}/attachment")
    @ResponseBody
    public ResponseEntity<byte[]> getAttachmentBytes(@PathVariable int id) {
        Attachment attachment = ticketService.get(id).getAttachment();
        return ResponseEntity.ok()
                .contentType(MediaType.valueOf(attachment.getContentType()))
                .body(attachment.getBytes());
    }

    @GetMapping("/login")
    public String login(){
        return "login";
    }

    @GetMapping(value = "/register")
    public String register(){
        return "register";
    }

    @PostMapping(value = "/register")
    public String register(ch.supsi.webapp.model.User user){
        ticketService.postUser(user);
        return "redirect:/login";
    }

    @GetMapping("/ticket/search")
    @ResponseBody
    public List<TicketDTO> search(@RequestParam("q") String search, Model model){
        return ticketService.list(search).stream().map(TicketDTO::ticket2DTO).collect(Collectors.toList());
    }

    @GetMapping(value="/ticket/{id}/newComment")
    public String newComment(@PathVariable int id, Model model){
        checkTicketExists(id);
        model.addAttribute("ticketId", ticketService.get(id).getId());
        model.addAttribute("ticketTitle", ticketService.get(id).getTitle());
        return "new-comment";
    }

    @PostMapping(value="/ticket/{id}/newComment")
    public String addNewComment(@PathVariable int id, Comment comment){
        checkTicketExists(id);
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Comment newComment = new Comment();
        newComment.setText(comment.getText());
        newComment.setAuthor(ticketService.findUserByUsername(user.getUsername()));
        newComment.setCreation_date(new Date());
        newComment.setReplies(new ArrayList<>());
        Ticket ticket = this.ticketService.get(id);
        this.ticketService.addNewComment(ticket,newComment);
        return "redirect:/ticket/{id}";
    }

    @GetMapping(value="/ticket/{id}/replyComment/{commentId}")
    public String newReplyComment(@PathVariable int id, @PathVariable int commentId, Model model){
        checkTicketExists(id);
        Optional<Comment> comment = this.commentService.getById(commentId);
        if(comment.isEmpty()) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Comment not found");
        model.addAttribute("ticketId", ticketService.get(id).getId());
        model.addAttribute("ticketTitle", ticketService.get(id).getTitle());
        Comment commentToReply = comment.get();
        model.addAttribute("comment",commentToReply);
        return "reply-comment";
    }

    @PostMapping(value="/ticket/{id}/replyComment/{commentId}")
    public String replyComment(@PathVariable int id,@PathVariable int commentId, Comment reply){
        Optional<Comment> comment = this.commentService.getById(commentId);
        if(comment.isEmpty()) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Comment not found");

        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Comment newReply = new Comment();
        newReply.setText(reply.getText());
        newReply.setAuthor(ticketService.findUserByUsername(user.getUsername()));
        newReply.setCreation_date(new Date());
        newReply.setReplies(new ArrayList<>());
        this.commentService.replyToComment(comment.get(),newReply);
        return "redirect:/ticket/{id}";
    }

    @GetMapping(value="/ticket/{id}/fast-edit")
    public String fastEdit(@PathVariable int id, Model model){
        checkTicketExists(id);
        model.addAttribute("ticket", ticketService.get(id));
        return "fast-edit";
    }



    private void checkTicketExists(int id){
        if (!ticketService.exists(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource not found");
    }

}

