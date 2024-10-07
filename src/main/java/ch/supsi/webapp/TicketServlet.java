package ch.supsi.webapp;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(value = "/tickets/*")
public class TicketServlet extends HttpServlet {

    private final List<Ticket> tickets = new ArrayList<>();
    private final ObjectMapper om = new ObjectMapper();

    /**
     * private
     */
    private String[] tokenizePath(HttpServletRequest req){
        if(req.getPathInfo() == null)
            return new String[0];
        else
            return req.getPathInfo().split("/");
    }

    private Ticket findOne(String id){
        Optional<Ticket> ticket = tickets.stream().filter(t -> t.getId().equals(id)).findFirst();
        return ticket.orElse(null);

    }

    private void notFound(HttpServletResponse res) {
        res.setStatus(404);
    }

    private void badRequest(HttpServletResponse res) {
        res.setStatus(400);
    }

    private void noContent(HttpServletResponse res) {
        res.setStatus(204);
    }

    private void created(HttpServletResponse res, Object obj) throws IOException {
        res.setStatus(201);
        success(res, obj);
    }

    // Metodo di stampa se tutto è andato a buon fine
    private void success(HttpServletResponse res, Object obj) throws IOException {
        res.setContentType("application/json");
        om.writerWithDefaultPrettyPrinter().writeValue(res.getWriter(), obj);
    }

    /**
     * protected
     */
    // Metodo per stampare i tickets o uno specifico
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String[] paths = tokenizePath(req);
        if(paths.length == 0){               // /tickets or /tickets/
            success(res, tickets);
        } else if (paths.length == 2){        // /tickets/{id}
            Ticket ticket = findOne(paths[1]);
            if(ticket != null)
                success(res, ticket);
            else{
                notFound(res);
            }
        } else {
            badRequest(res);
        }
    }

    // Metodo per aggiungere un ticket
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        Ticket ticket = om.readValue(req.getInputStream(), Ticket.class);
        ticket.setId(UUID.randomUUID().toString());

        tickets.add(ticket);
        created(res, ticket);
    }

    // Metodo per modificare un ticket
    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String[] paths = tokenizePath(req);
        Ticket originalTicket = findOne(paths[1]);
        if(paths.length == 2) {               // /tickets/{id}
            if (originalTicket != null) {
                Ticket ticket = om.readValue(req.getInputStream(), Ticket.class);
                ticket.setId(originalTicket.getId());
                tickets.remove(originalTicket);
                tickets.add(ticket);
                success(res, ticket);
            } else {
                notFound(res);
            }
        } else {
            badRequest(res);
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse res) {
        String[] paths = tokenizePath(req);
        Ticket originalTicket = findOne(paths[1]);
        if(paths.length == 2) {
            if (originalTicket != null) {
                tickets.remove(originalTicket);
                noContent(res);
            } else {
                notFound(res);
            }
        } else {
            badRequest(res);
        }
    }

    /**
     * public
     */
    @Override
    public void service(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        if (request.getMethod().equalsIgnoreCase("PATCH")){
            doPatch(request, response);
        } else {
            super.service(request, response);
        }
    }

    public void doPatch(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String[] paths = tokenizePath(req);
        Ticket originalTicket = findOne(paths[1]);
        if(paths.length == 2) {               // /tickets/{id}
            if (originalTicket != null) {
                Ticket requestTicket = om.readValue(req.getInputStream(), Ticket.class);
                if(requestTicket.getTitle() != null){
                    originalTicket.setTitle(requestTicket.getTitle());
                }
                if(requestTicket.getDescription() != null){
                    originalTicket.setDescription(requestTicket.getDescription());
                }
                if(requestTicket.getAuthor() != null){
                    originalTicket.setAuthor(requestTicket.getAuthor());
                }
                success(res, originalTicket);
            } else {
                notFound(res);
            }
        } else {
            badRequest(res);
        }
    }
}

