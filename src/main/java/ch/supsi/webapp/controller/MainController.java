package ch.supsi.webapp.controller;

import ch.supsi.webapp.model.Attachment;
import ch.supsi.webapp.model.Ticket;
import ch.supsi.webapp.service.TicketService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;

@Controller
public class MainController {

    private TicketService ticketService;

    public MainController(TicketService service) {
        this.ticketService = service;
    }

    @ModelAttribute("servletPath")
    public String contextPath(final HttpServletRequest request) {
        return request.getServletPath();
    }

    @GetMapping("/")
    public String index(Model model){
        model.addAttribute("tickets", ticketService.getAll());
        return "index-card";
    }

    @GetMapping("/home-table")
    public String grid(Model model){
        model.addAttribute("tickets", ticketService.getAll());
        return "index";
    }

    @GetMapping("/ticket/{id}")
    public String detail(@PathVariable int id, Model model){
        checkTicketExists(id);
        model.addAttribute("ticket", ticketService.get(id));
        return "detail";
    }

    @GetMapping("/ticket/new")
    public String newPost(Model model){
        model.addAttribute("ticket", new Ticket());
        model.addAttribute("isNew", true);
        model.addAttribute("users", ticketService.getUsers());
        return "edit";
    }

    @PostMapping("/ticket/new")
    public String post(Ticket ticket, @RequestParam("file") MultipartFile file) throws IOException {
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
        model.addAttribute("users", ticketService.getUsers());
        return "edit";
    }

    @PostMapping("/ticket/{id}/edit")
    public String put(@PathVariable int id, Ticket updatedTicket) throws IOException {
        Ticket ticket = ticketService.get(id);
        ticket.setType(updatedTicket.getType());
        ticket.setAuthor(updatedTicket.getAuthor());
        ticket.setTitle(updatedTicket.getTitle());
        ticket.setType(updatedTicket.getType());
        ticket.setStatus(updatedTicket.getStatus());
        ticket.setDescription(updatedTicket.getDescription());
        ticketService.put(ticket);
        return "redirect:/ticket/{id}";
    }

    @GetMapping(value = "/ticket/{id}/delete")
    public String detail(@PathVariable int id){
        ticketService.delete(id);
        return "redirect:/";
    }

    private void checkTicketExists(int id){
        if (!ticketService.exists(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource not found");
    }

}
