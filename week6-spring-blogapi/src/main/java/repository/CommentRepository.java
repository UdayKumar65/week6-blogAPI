package repository;

import java.util.List;

import javax.xml.stream.events.Comment;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Long> {

	entity.Comment save(entity.Comment comment);

	List<entity.Comment> findByPostId(Long postId);}