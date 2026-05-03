//package com.example.demo.service;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import com.example.demo.model.Boy;
//import com.example.demo.repository.BoyRepository;
//
//@Service
//public class BoyService {
//
//    @Autowired
//    private BoyRepository repo;
//
//    public Boy addBoy(Boy boy) {
//        return repo.save(boy);
//    }
//
//    public void deleteBoy(Long id) {
//        repo.deleteById(id);
//    }
//}
package com.example.demo.service;
import com.example.demo.model.Boy;
import com.example.demo.repository.BoyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class BoyService {
    @Autowired
    private BoyRepository repo;

    public Boy addBoy(Boy boy){
if(boy.getAge()<18){
    throw new RuntimeException("not possible age is empty");
}
    return repo.save(boy);
}
public String deleteBoy(Long id){
        repo.deleteById(id);
        return "deleted ";
}
public List<Boy> getAll() {
    return repo.findAll();
}
}