package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Driver;

public interface DriverService {

	void add(Driver d);
	List<Driver> display();
}
