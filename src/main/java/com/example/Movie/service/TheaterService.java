package com.example.Movie.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Movie.constants.ResCodeMessage;
import com.example.Movie.dao.TheaterDao;
import com.example.Movie.entity.Theater;
import com.example.Movie.request.TheaterReq;
import com.example.Movie.response.BasicRes;

@Service
public class TheaterService {

	@Autowired
	private TheaterDao theaterDao;

	public BasicRes add(TheaterReq req) {

		try {
			for (Theater item : req.getTheaterList()) {
				theaterDao.add(item.getAddress(), item.getName(), item.getPhone());
			}

		} catch (Exception e) {
			throw e;
		}

		return new BasicRes(ResCodeMessage.SUCCESS.getCode(), ResCodeMessage.SUCCESS.getMessage());
	}

}
