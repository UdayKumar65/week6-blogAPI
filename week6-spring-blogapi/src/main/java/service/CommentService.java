package service;

import java.util.List;

import entity.Comment;



public interface CommentService {

    Comment createComment(Long postId, Comment comment);

    List<Comment> getCommentsByPostId(Long postId);

    Comment getCommentById(Long id);

    Comment updateComment(Long id, Comment comment);

    void deleteComment(Long id);
}