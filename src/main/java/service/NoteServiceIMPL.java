package service;

import model.Notes;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import repository.NoteRepository;

@Service
public abstract class NoteServiceIMPL implements  NoteService {

    private  final NoteRepository noteRepository;
    public NoteServiceIMPL (NoteRepository noteRepository){
        this.noteRepository= noteRepository;
    }


    @Override
    public void addNote(Notes note) {
        noteRepository.save(note);
    }

    @Override
    public Notes updateNote(Notes note) {
        return noteRepository.save(note);
    }

    @Override
    public void deleteNote(int id) {
        noteRepository.deleteById(id);
    }

    @Override
    public Notes getNote(int id) {
        return noteRepository.findById(id).orElseThrow(() -> new RuntimeException("Note.not.found"));
    }

    @Override
    public Page<Notes> getAllNotes(Pageable pageable) {
        return noteRepository.findAll(pageable);
    }

    @Override
    public Page<Notes> findByTitle(String title, Pageable pageable) {
        return noteRepository.findByTitleContaining(title, pageable);
    }

}
