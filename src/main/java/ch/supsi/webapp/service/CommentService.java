package ch.supsi.webapp.service;

import ch.supsi.webapp.model.Comment;
import ch.supsi.webapp.repository.CommentRepository;
import ch.supsi.webapp.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CommentService {

    private final UserRepository userRepository;
    private final CommentRepository commentRepository;
    private PasswordEncoder encoder = new BCryptPasswordEncoder();

    public CommentService(UserRepository userRepository,
                          CommentRepository commentRepository) {
        this.userRepository = userRepository;
        this.commentRepository = commentRepository;
    }

    public void replyToComment(Comment comment, Comment reply){
        reply.setParent(comment);
        Comment addedReply = this.commentRepository.save(reply);
        comment.getReplies().add(addedReply);
        this.commentRepository.save(comment);
    }

    public Optional<Comment> getById(int id){
        return this.commentRepository.findById(id);
    }

    public void deleteComment(Comment comment){
        if(comment.getParent() != null){
            Comment parent = comment.getParent();
            parent.getReplies().remove(comment);
        }
        this.commentRepository.delete(comment);
    }

}

