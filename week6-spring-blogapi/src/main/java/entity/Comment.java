package entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Data
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String message;

    @ManyToOne
    @JoinColumn(name = "post_id")
    private Post post;

	public void setPost1(Post post2) {
		// TODO Auto-generated method stub
		
	}

	public Object getMessage() {
		// TODO Auto-generated method stub
		return null;
	}

	public void setMessage(Object message2) {
		// TODO Auto-generated method stub
		
	}

	public void setPost(Post post2) {
		// TODO Auto-generated method stub
		
	}
}