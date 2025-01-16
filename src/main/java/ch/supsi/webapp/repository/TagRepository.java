package ch.supsi.webapp.repository;

import ch.supsi.webapp.model.Tag;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TagRepository extends JpaRepository<Tag, String> { }
