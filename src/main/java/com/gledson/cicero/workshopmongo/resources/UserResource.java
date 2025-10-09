package com.gledson.cicero.workshopmongo.resources;

import com.gledson.cicero.workshopmongo.domain.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping(value = "/users")
public class UserResource {

    @RequestMapping(method = RequestMethod.GET) // mesma coisa de usar @GetMapping
    public ResponseEntity<List<User>> findAll(){
        User maria = new User("1", "Maria Alves Gomes", "maee10@gmail.com");
        User davi = new User("2", "Davi Oliveira Gomes", "daviMeuAmor@gmail.com");
        User jose = new User("3", "Jose Gomes Neto", "meuPaiComDeus@gmail.com");
        List <User> list = new ArrayList<>(Arrays.asList(maria, davi, jose));
        return ResponseEntity.ok().body(list);

    }
}
