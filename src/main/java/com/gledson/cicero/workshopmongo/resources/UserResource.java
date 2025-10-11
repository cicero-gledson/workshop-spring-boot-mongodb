package com.gledson.cicero.workshopmongo.resources;

import com.gledson.cicero.workshopmongo.domain.User;
import com.gledson.cicero.workshopmongo.dto.UserDTO;
import com.gledson.cicero.workshopmongo.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping(value = "/users")
public class UserResource {

    @Autowired
    private UserService service;

    @RequestMapping(method = RequestMethod.GET) // mesma coisa de usar @GetMapping
    public ResponseEntity<List<UserDTO>> findAll(){
        List <UserDTO> listDTO = service.findAll().stream().map(x -> new UserDTO(x)).toList() ;
        return ResponseEntity.ok().body(listDTO);
    }
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public ResponseEntity<UserDTO> findById(@PathVariable String id){
        User obj = service.findById(id);
        return ResponseEntity.ok().body(new UserDTO(obj));
    }
}
