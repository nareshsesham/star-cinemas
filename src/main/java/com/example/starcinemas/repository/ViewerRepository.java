package com.example.starcinemas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.starcinemas.entity.Viewer;
@Repository
public interface ViewerRepository extends JpaRepository<Viewer, Long> {

}
