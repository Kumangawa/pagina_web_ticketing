package ch.supsi.webapp.repository;

import ch.supsi.webapp.model.Status;
import ch.supsi.webapp.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Integer> {

    List<Ticket> findTop5ByStatusOrderByDateDesc(Status ticketStatus);
    List<Ticket> findAllByOrderByDateDesc();
}
