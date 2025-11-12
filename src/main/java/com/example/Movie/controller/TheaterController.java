package com.example.Movie.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import com.example.Movie.request.TheaterReq;
import com.example.Movie.response.BasicRes;
import com.example.Movie.service.TheaterService;

@CrossOrigin
@RestController
public class TheaterController {

	@Autowired
	private TheaterService theaterService;
	
	@PostMapping(value = "add_theater")
	public BasicRes add(@RequestBody TheaterReq req) {
		return theaterService.add(req);
	}
	
}
