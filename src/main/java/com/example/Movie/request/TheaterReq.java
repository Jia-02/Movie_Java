package com.example.Movie.request;

import java.util.List;

import com.example.Movie.entity.Theater;

public class TheaterReq {

	private List<Theater> theaterList;

	public TheaterReq() {
		super();
		// TODO Auto-generated constructor stub
	}

	public TheaterReq(List<Theater> theaterList) {
		super();
		this.theaterList = theaterList;
	}

	public List<Theater> getTheaterList() {
		return theaterList;
	}

	public void setTheaterList(List<Theater> theaterList) {
		this.theaterList = theaterList;
	}

}
