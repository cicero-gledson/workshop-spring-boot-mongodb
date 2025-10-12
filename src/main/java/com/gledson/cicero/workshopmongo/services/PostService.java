package com.gledson.cicero.workshopmongo.services;

import com.gledson.cicero.workshopmongo.domain.Post;
import com.gledson.cicero.workshopmongo.domain.User;
import com.gledson.cicero.workshopmongo.dto.UserDTO;
import com.gledson.cicero.workshopmongo.repository.PostRepository;
import com.gledson.cicero.workshopmongo.repository.UserRepository;
import com.gledson.cicero.workshopmongo.services.exception.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PostService {

    @Autowired
    private PostRepository repo;

    public Post findById(String id){
        Optional<Post> optionalUser = repo.findById (id);
        return optionalUser.orElseThrow (() -> new ObjectNotFoundException("Objeto não encontrado."));
    }

    public List<Post> findByTitle (String text){
        return repo.findByTitleContainingIgnoreCase(text);
    }
}
