//package com.example.demo.repository;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import com.example.demo.model.Boy;
//
//public interface BoyRepository extends JpaRepository<Boy, Long> {
//}
package com.example.demo.repository;
import com.example.demo.model.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BoyRepository extends JpaRepository<Boy,Long>{}