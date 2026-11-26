package com.dt2.zegotauser.controllers;

import com.dt2.zegotauser.entities.User;
import com.dt2.zegotauser.repositories.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserRepository repository;
    public UserController(UserRepository repository){
        this.repository=repository;
    }

    @GetMapping
    public List<User> show(){
        return repository.findAll();
    }

    @PostMapping
    public String create(@RequestBody User use){
        return "User salvo " + repository.save(use);
    }


    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
        try {
            repository.deleteById(id);
            return "excluido com sucesso!";
        }
        catch (Exception e){
            return "Não foi possivel exluir!";
        }
    }

    @GetMapping("/{id}")
    public void findid(@PathVariable Long id){
        repository.findById(id);
    }

    @PutMapping("/{id}")
    public void update (@PathVariable Long id, @RequestBody User u){
        User user = repository.getReferenceById(id);
        user.setName(u.getName());
        user.setEmail(u.getEmail());
        user.setCpf(u.getCpf());
        user.setPassword(u.getPassword());
        user.setAge(u.getAge());
        repository.save(u);
    }




}
