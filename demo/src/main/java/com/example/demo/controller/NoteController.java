package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;
import com.example.demo.model.Note;
import com.example.demo.repository.NoteRepository;

@RestController
@RequestMapping("/api")
public class NoteController {

    @Autowired
    private NoteRepository repo;

    @GetMapping("/auth/login")
    public String login(@RequestParam String username) {
        return "token_" + username;
    }

    @GetMapping("/auth/oauth/google")
    public String oauth() {
        return "OAuth Login Success";
    }

    @GetMapping("/notes")
    public List<Note> getAll() {
        return repo.findAll();
    }

    @PostMapping("/notes")
    public Note create(@RequestBody Note note) {
        return repo.save(note);
    }

    @PutMapping("/notes/{id}")
    public Note update(@PathVariable Long id, @RequestBody Note n) {
        Note note = repo.findById(id).orElseThrow();
        note.setTitle(n.getTitle());
        note.setContent(n.getContent());
        return repo.save(note);
    }

    @DeleteMapping("/notes/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}