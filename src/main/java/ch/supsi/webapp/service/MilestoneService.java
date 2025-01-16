package ch.supsi.webapp.service;

import ch.supsi.webapp.model.Milestone;
import ch.supsi.webapp.model.Status;
import ch.supsi.webapp.model.Ticket;
import ch.supsi.webapp.model.User;
import ch.supsi.webapp.repository.MilestoneRepository;
import ch.supsi.webapp.repository.RoleRepository;
import ch.supsi.webapp.repository.TicketRepository;
import ch.supsi.webapp.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class MilestoneService {
    private final TicketRepository ticketRepository;
    private final MilestoneRepository milestoneRepository;
    private final UserRepository userRepository;

    public MilestoneService(TicketRepository ticketRepository, MilestoneRepository milestoneRepository, UserRepository userRepository) {
        this.ticketRepository = ticketRepository;
        this.milestoneRepository = milestoneRepository;
        this.userRepository = userRepository;
    }

    public List<Milestone> getAll(){
        return milestoneRepository.findAll();
    }

    public Milestone get(int id){
        return milestoneRepository.findById(id).get();
    }

    public Milestone post(Milestone milestone){
        milestone.setStatus(false);
        milestone.setCreation_date(new Date());
        return milestoneRepository.save(milestone);
    }

    public Milestone put(Milestone milestone) {
        return milestoneRepository.save(milestone);
    }

    public boolean exists(int id) {
        return milestoneRepository.existsById(id);
    }

    public User findUserByUsername(String username) {
        return userRepository.findUserByUsername(username);
    }
}
