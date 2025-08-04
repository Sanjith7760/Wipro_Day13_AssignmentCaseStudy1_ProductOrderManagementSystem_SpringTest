package com.example.springtest.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springtest.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long>{

}
