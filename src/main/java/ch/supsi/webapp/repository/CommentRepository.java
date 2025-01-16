package ch.supsi.webapp.repository;

import ch.supsi.webapp.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Integer> {

}

