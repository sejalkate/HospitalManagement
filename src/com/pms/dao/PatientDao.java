package com.pms.dao;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.pms.entity.Patient;

public class PatientDao {
	
	
	
	private  static final String URL="jdbc:mysql://localhost:3307/hospital";
	private  static final String Username="root";
	private  static final String password="tiger";
	private PreparedStatement psmt=null;
	private Connection con=null;
	
	public Connection getdbConnection() throws Exception
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		con=DriverManager.getConnection(URL, Username, password);
		return con;
	}
	
public void addPatient(Patient p) throws Exception
{
	String sql="insert into patient values(?,?,?)";
	psmt=getdbConnection().prepareStatement(sql);
	System.out.println("Connection Established");
	psmt.setInt(1, p.getId());
	psmt.setString(2, p.getName());
	psmt.setInt(3, p.getAge());
	psmt.executeUpdate();
	System.out.println("Inserted");
	
}
public void updatePatient(Patient p)
{
	
}
public void deletePatient(int id)
{
	
}
public void viewPatients() throws Exception
{
	String sql="select * from patient";
	psmt=getdbConnection().prepareStatement(sql);
	ResultSet rs=psmt.executeQuery();
	while(rs.next())
	{
		System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3));
	}
	
}


public void addPatients(ArrayList<Patient>al) throws Exception
{
	for (Patient patient : al) {
		addPatient(patient);
	}
	System.out.println("arraylist inserted");
}

public ArrayList<Patient> getListofPatients() throws SQLException, Exception
{
	ArrayList<Patient>all=new ArrayList<Patient>();
	String sql="select * from patient";
	psmt=getdbConnection().prepareStatement(sql);
	ResultSet rs=psmt.executeQuery();
	while(rs.next())
	{
		Patient p=new Patient(rs.getInt(1), rs.getString(2), rs.getInt(3));
		all.add(p);
	}
	
	
	return all;
}

public Patient getPatientbyId(int id) throws Exception
{
	String sql="select * from patient where id=?";
	Patient p=null;
	psmt=getdbConnection().prepareStatement(sql);
	psmt.setInt(1, id);
	ResultSet rs=psmt.executeQuery();
	while(rs.next())
	{
	 p=new Patient(rs.getInt(1), rs.getString(2), rs.getInt(3));
		
	}
	return p;
}

}
