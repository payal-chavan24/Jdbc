package com.controrller;

import com.service1.EmplyoeeService;

public class Emplyoee_controller {
public static void main(String[] args)throws Exception {
	EmplyoeeService e=new EmplyoeeService();
	//e.insertData();
	//e.deleteData();
	//e.updateData();
	e.getAllData();
}
}
