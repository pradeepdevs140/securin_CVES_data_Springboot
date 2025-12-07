package com.example.securin.NVD.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.securin.NVD.Entity.Cve;

public interface CveRepository extends JpaRepository<Cve, String> {}

