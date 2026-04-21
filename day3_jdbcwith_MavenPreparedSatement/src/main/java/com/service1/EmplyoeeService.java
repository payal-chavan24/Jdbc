package com.service1;

import com.dao.EmplyoeeDao;

public class EmplyoeeService {
	public void insertData() throws Exception {
		EmplyoeeDao ee = new EmplyoeeDao();
		ee.insertData();
	}

	public void deleteData() throws Exception {
		EmplyoeeDao ee = new EmplyoeeDao();
		ee.deletData();
	}

	public void updateData() throws Exception {
		EmplyoeeDao ee = new EmplyoeeDao();
		ee.updateData();
	}
	public void getAllData() throws Exception {
		EmplyoeeDao ee = new EmplyoeeDao();
		ee.getAllData();
	}

}
