package com.alura.literalura.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "books")
public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    @ManyToOne(fetch = FetchType.EAGER)
    private Autor author;
    private List<String> languages = new ArrayList<>();
    private int downloads;

    public Livro() { }

    public Livro(LivroRecord livroRecord) {
        this.title = livroRecord.title();
        this.languages = livroRecord.languages();
        this.author = new Autor(livroRecord.author().getFirst());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Autor getAuthor() {
        return author;
    }

    public void setAuthor(Autor author) {
        this.author = author;
    }

    public List<String> getLanguages() {
        return languages;
    }

    public void setLanguages(List<String> languages) {
        this.languages = languages;
    }

    @Override
    public String toString() {
        return "\n---------------------" +
                "\nTitle: " + title +
                "\nAuthor: " + author.getName() +
                "\nLanguages: " + languages +
                "\n---------------------";
    }
}
