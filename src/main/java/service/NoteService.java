package service;

import model.Notes;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface NoteService {

    void addNote(Notes note);
    Notes updateNote(Notes note);
    void deleteNote(int id);
    Notes getNote(int id);
    Page<Notes> getAllNotes(Pageable pageable);
    Page<Notes> findByTitle(String title, Pageable pageable);

}
