package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Driver;
import com.example.demo.service.DriverService;

@RestController
public class DriverController {

	@Autowired
	private DriverService ds;
	
	@GetMapping("display")
	public List<Driver> displayDrivers(){
		return ds.display();
	}
	
	@PostMapping("add")
	public void addDriver(Driver d) {
		ds.add(d);
	}
}
