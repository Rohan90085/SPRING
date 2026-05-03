package com.example.demo.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo.service.BoyService;
import com.example.demo.model.Boy;
import java.util.List;

@RestController
@RequestMapping("/")
public class BoyController{
    @Autowired
    private BoyService service;
    @GetMapping
    public List<Boy> all(){
        return service.getAll();
    }
    @PostMapping
    public Boy addBoy(@RequestBody Boy boy){
        return service.addBoy(boy);
    }
   @DeleteMapping("/{id}")
    public String deleteBoy(@PathVariable Long id){
        service.deleteBoy(id);
        return "deleted success";
   }
}