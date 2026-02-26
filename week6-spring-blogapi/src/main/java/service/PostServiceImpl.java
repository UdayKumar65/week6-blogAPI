package service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import entity.Post;
import exception.ResourceNotFoundException;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import repository.PostRepository;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private PostRepository postRepository;

    public Post createPost1(Post post) {
        return postRepository.save(post);
    }

    @Override
    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    @Override
    public Post getPostById(Long id) {
        return postRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Post", "id", id));
    }

    @Override
    public Post updatePost(Long id, Post post) {
        Post existing = getPostById(id);
        existing.setTitle(post.getTitle());
      
        return postRepository.save(existing);
    }

    @Override
    public void deletePost(Long id) {
        postRepository.delete(getPostById(id));
    }

	@AttributeOverrides(value = { @AttributeOverride(column = @Column, name = "") })
	public Post createPost(Post post) {
		// TODO Auto-generated method stub
		return null;
	}

	public Post updatePost1(Long id, Post post) {
		// TODO Auto-generated method stub
		return null;
	}
}