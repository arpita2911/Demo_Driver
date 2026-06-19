package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Driver;
import com.example.demo.repository.DriverRepository;

@Service
public class DriverServiceImpl implements DriverService {

	
	@Autowired
	private DriverRepository dr;
	
	@Override
	public void add(Driver d) {
		// TODO Auto-generated method stub
			dr.save(d);

	}

	@Override
	public List<Driver> display() {
		// TODO Auto-generated method stub
		return dr.findAll();
	}

}
