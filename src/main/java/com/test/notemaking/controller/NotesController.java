package com.test.notemaking.controller;

import com.test.notemaking.entity.NoteDto;
import com.test.notemaking.entity.Notes;
import com.test.notemaking.repo.NotesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/notes")
@CrossOrigin(origins = "http://localhost:3000")
public class NotesController {

    @Autowired
    private NotesRepository repo;

    @GetMapping("/get")
    public List<Notes> getNotes() { return repo.findAll(); }

    @PostMapping("/save")
    public Notes createNote(@RequestBody NoteDto noteDto) {
        Notes note=Notes.builder()
                .content(noteDto.getContent())
                .title(noteDto.getTitle())
                .build();
        return repo.save(note);
    }

    @PutMapping("/{id}")
    public Notes updateNote(@PathVariable int id, @RequestBody Notes n) {
        Notes note = repo.findById(id).orElseThrow();
        note.setTitle(n.getTitle());
        note.setContent(n.getContent());
        return repo.save(note);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteNote(@PathVariable int id) {
        repo.deleteById(id);
    }

}
