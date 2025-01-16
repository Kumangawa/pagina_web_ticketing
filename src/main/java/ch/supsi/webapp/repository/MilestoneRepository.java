package ch.supsi.webapp.repository;

import ch.supsi.webapp.model.Milestone;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MilestoneRepository extends JpaRepository<Milestone, Integer> { }
