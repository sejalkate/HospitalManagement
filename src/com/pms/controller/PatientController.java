package com.pms.controller;

import java.util.ArrayList;
import java.util.Scanner;

import com.pms.dao.PatientDao;
import com.pms.entity.Patient;

public class PatientController {
public static void main(String[] args) throws Exception {
	PatientDao dao=new PatientDao();
	//dao.addPatient(new Patient(102, "Sakshi", 15));
	//dao.viewPatients();
	
	ArrayList<Patient> alp=new ArrayList<Patient>();
	alp.add(new Patient(11, "samrudhhi", 23));
	alp.add(new Patient(12, "Ganesh", 21));
	alp.add(new Patient(13, "Shital", 25));
	
	//dao.addPatients(alp);
	
	//dao.viewPatients();
	//ArrayList <Patient> al=dao.getListofPatients();
	//System.out.println(al);
	System.out.println(dao.getPatientbyId(101));;
	
	
	Scanner sc=new Scanner(System.in);
	System.out.println("enter a choice \n1.AddPatient \n2.deletePatient");
	int choice=sc.nextInt();
	
	switch(choice)
	{
	case 1:
		System.out.println("Enter Id,name, age");
		dao.addPatient(new Patient(sc.nextInt(), sc.next(), sc.nextInt()));
		break;
	case 2:
		System.out.println("Enter Id to delete patient");
		dao.deletePatient(sc.nextInt());
		break;
	}
}
}
