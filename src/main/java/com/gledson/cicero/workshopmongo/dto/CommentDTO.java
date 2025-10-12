package com.gledson.cicero.workshopmongo.dto;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;

public class CommentDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    private String text;
    private Instant dataHora;
    private AuthorDTO author;

    public CommentDTO(){
    }
    public CommentDTO(String text, Instant dataHora, AuthorDTO author) {
        this.text = text;
        this.dataHora = dataHora;
        this.author = author;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public Instant getDataHora() {
        return dataHora;
    }

    public void setDataHora(Instant dataHora) {
        this.dataHora = dataHora;
    }

    public AuthorDTO getAuthor() {
        return author;
    }

    public void setAuthor(AuthorDTO author) {
        this.author = author;
    }
}
