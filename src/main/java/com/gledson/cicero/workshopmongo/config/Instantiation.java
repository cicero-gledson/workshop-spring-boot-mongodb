package com.gledson.cicero.workshopmongo.config;

import com.gledson.cicero.workshopmongo.domain.Post;
import com.gledson.cicero.workshopmongo.domain.User;
import com.gledson.cicero.workshopmongo.dto.AuthorDTO;
import com.gledson.cicero.workshopmongo.dto.UserDTO;
import com.gledson.cicero.workshopmongo.repository.PostRepository;
import com.gledson.cicero.workshopmongo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

@Configuration
public class Instantiation implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PostRepository postRepository;

    @Override
    public void run(String... args) throws Exception {
        userRepository.deleteAll();
        postRepository.deleteAll();

        User maria = new User (null, "Maria Brown", "maria@gmail.com");
        User alex = new User (null, "Alex Green", "alex@gmail.com");
        User bob = new User (null, "Bob Grey", "bob@gmail.com");
        userRepository.saveAll(Arrays.asList(maria, alex, bob));

        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        Post post1 = new Post(null
                , LocalDateTime.parse( "27/12/2024 17:43", dateTimeFormatter)
                .atZone(ZoneId.systemDefault()).toInstant()
                , "Feliz aniversário!"
                , "Seja muito feliz nesse dia epecial. Deu o abençoe", new AuthorDTO(alex));

        Post post2 = new Post(null, Instant.now(), "Como estão os estudos?"
                , "E aí, Alex, como vão os estudos? Eu estou estudando Java agora", new AuthorDTO(alex));

        Post post3 = new Post(null,
                LocalDateTime.parse( "11/10/2025 17:43", dateTimeFormatter)
                .atZone(ZoneId.systemDefault()).toInstant(), "Seu nome"
                , "Bob, seu nome é Roberto?", new AuthorDTO(bob));

        postRepository.saveAll(Arrays.asList(post1, post2, post3));

        alex.getPosts().addAll(Arrays.asList(post1, post2));
        userRepository.save(alex);

        bob.getPosts().add(post3);
        userRepository.save(bob);



    }
}
