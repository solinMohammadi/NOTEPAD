package repository;

import model.Notes;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoteRepository extends JpaRepository<Notes , Integer> {

    Page<Notes> findByTitleContaining(String title, Pageable pageable);
}
