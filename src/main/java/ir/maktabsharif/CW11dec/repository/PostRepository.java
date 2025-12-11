package ir.maktabsharif.CW11dec.repository;

import ir.maktabsharif.CW11dec.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {
}
