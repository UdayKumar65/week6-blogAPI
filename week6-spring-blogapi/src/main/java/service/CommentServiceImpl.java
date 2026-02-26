package service;

import java.util.List;

import org.springframework.stereotype.Service;

import entity.Comment;
import entity.Post;
import exception.ResourceNotFoundException;
import repository.CommentRepository;
import repository.PostRepository;

@Service
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;

    public CommentServiceImpl(CommentRepository commentRepository,
                              PostRepository postRepository) {
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
    }

    @Override
    public Comment createComment(Long postId, Comment comment) {

        Post post = postRepository.findById(postId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Post", "id", postId));

        comment.setPost1(post);
        return commentRepository.save(comment);
    }

    @Override
    public List<Comment> getCommentsByPostId(Long postId) {

        // Verify post exists
        postRepository.findById(postId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Post", "id", postId));

        return commentRepository.findByPostId(postId);
    }

    @Override
    public Comment getCommentById(Long id) {
        return (Comment) commentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Comment", "id", id));
    }

    @SuppressWarnings("unchecked")
	@Override
    public Comment updateComment(Long id, Comment comment) {
        Comment existingComment = getCommentById(id);
        existingComment.setMessage(((Comment) comment).getMessage());
        return commentRepository.save((Comment) existingComment);
    }

    @Override
    public void deleteComment(Long id) {
        Comment comment = getCommentById(id);
        commentRepository.delete((javax.xml.stream.events.Comment) comment);
    }

	public Comment createComment1(Long postId, Comment comment) {
		// TODO Auto-generated method stub
		return null;
	}

	public Comment updateComment1(Long id, Comment comment) {
		// TODO Auto-generated method stub
		return null;
	}
}