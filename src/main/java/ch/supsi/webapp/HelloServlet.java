package ch.supsi.webapp;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Map;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(value = "/tickets")
public class HelloServlet extends HttpServlet {

    private ArrayList<Ticket> tickets = new ArrayList<>();
    private ObjectMapper objectMapper = new ObjectMapper();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {

        res.setContentType("application/json");

        PrintWriter out = res.getWriter();

        String json = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(tickets);

        out.write(json);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("application/json");
        res.setCharacterEncoding("UTF-8");

        // Leggi il corpo della richiesta
        BufferedReader reader = req.getReader();
        StringBuilder requestBody = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            requestBody.append(line);
        }

        // Verifica il tipo di contenuto della richiesta
        String contentType = req.getContentType();
        if (contentType != null) {
            if (contentType.startsWith("application/json")) {
                // Se la richiesta è in formato JSON, analizzala come JSON
                try {
                    ObjectMapper objectMapper = new ObjectMapper();
                    Ticket newTicket = objectMapper.readValue(requestBody.toString(), Ticket.class);
                    tickets.add(newTicket);

                    // Restituisci il nuovo Ticket appena inserito come risposta JSON a Postman   Non è necessario per funzionamento
                    PrintWriter out = res.getWriter();
                    objectMapper.writeValue(out, newTicket);
                } catch (JsonProcessingException e) {
                    res.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } else if (contentType.startsWith("application/x-www-form-urlencoded")) {
                // Se la richiesta è in formato query string nel corpo, analizzala come tale
                Map<String, String[]> parameters = req.getParameterMap();
                String title = parameters.get("title")[0];
                String description = parameters.get("description")[0];
                String author = parameters.get("author")[0];

                Ticket newTicket = new Ticket(title, description, author);
                tickets.add(newTicket);

                // Restituisci il nuovo Ticket appena inserito come risposta JSON a Postman   Non è necessario per funzionamento
                ObjectMapper objectMapper = new ObjectMapper();
                PrintWriter out = res.getWriter();
                objectMapper.writeValue(out, newTicket);
            } else {
                // Tipo di contenuto non supportato
                res.setStatus(HttpServletResponse.SC_UNSUPPORTED_MEDIA_TYPE);
            }
        } else {
            // Tipo di contenuto non specificato
            res.setStatus(HttpServletResponse.SC_UNSUPPORTED_MEDIA_TYPE);
        }
    }
}


