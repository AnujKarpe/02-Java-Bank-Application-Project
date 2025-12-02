package com.cjc.bms.service.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.cjc.bms.config.DbConnection;
import com.cjc.bms.model.Account;
import com.cjc.bms.servicee.RBI;

public class SBI implements RBI {

	Scanner sc = new Scanner(System.in);
	Connection con = DbConnection.getConnection();

	@Override
	public void createAccount() {
		Account ac = new Account();

		System.out.println("Enter Account Number");
		ac.setAcno(sc.nextInt());
		System.out.println("Enter Account Holders name ");
		ac.setName(sc.next() + sc.nextLine());
		System.out.println("Enter Account Holders Address");
		ac.setAddress(sc.next());
		System.out.println("Enter Account Holders Addhar Number");
		ac.setAddharno(sc.nextLong());
		System.out.println("Enter Account Holders Mobile Number");
		ac.setMobno(sc.nextLong());
		System.out.println("Enter Account Holders Pancard Number");
		ac.setPancardno(sc.next());
		System.out.println("Enter Account Holders Gender");
		ac.setGender(sc.next());
		System.out.println("Enter Account Holders Balance");
		ac.setBalance(sc.nextDouble());

		// Step 3 : Create SQL Query.
		String create = "create table account(acno int primary key , name varchar(25) , address varchar(25) , adharno bigint , mobno bigint , panno varchar(20) , gender varchar(6) , balance double )";
		String insert = "insert into account value(?,?,?,?,?,?,?,?)";

		// Step 4 : Create Prepared Statement(I) Object.
		try {
			PreparedStatement ps = con.prepareStatement(insert);
			ps.setInt(1, ac.getAcno());
			ps.setString(2, ac.getName());
			ps.setString(3, ac.getAddress());
			ps.setLong(4, ac.getAddharno());
			ps.setLong(5, ac.getMobno());
			ps.setString(6, ac.getPancardno());
			ps.setString(7, ac.getGender());
			ps.setDouble(8, ac.getBalance());

			// Step 5 : Execute SQL Query.
			ps.execute();

		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}

	@Override
	public void showDetails() {
		// Step 3 : Create SQL Query.
		System.out.println("Enter Account Holder Account Number");
		int acno = sc.nextInt();

		String sql = "select * from account where acno = ?";

		// Step 4 : Create PreparedStatement(I) Object.
		try {
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, acno);

			// Step 5 : Execute SQL Query.
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				System.out.println("**********Account Holder Information**********");
				System.out.println("Account Holder No : " + rs.getInt("acno"));
				System.out.println("Account Holder Name : " + rs.getString("name"));
				System.out.println("Account Holder Address : " + rs.getString("address"));
				System.out.println("Account Holder Adhar Number : " + rs.getLong("adharno"));
				System.out.println("Account Holder Phone NUmber : " + rs.getLong("mobno"));
				System.out.println("Account Holder Pan Number : " + rs.getString("panno"));
				System.out.println("Account Holder Gender : " + rs.getString("gender"));
				System.out.println("Account Holder Balance : " + rs.getDouble("balance"));

			} else {
				System.out.println("No Account Holder found!!!");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	public void depositeMoney() {
		// TODO Auto-generated method stub

	}

	@Override
	public void withdrawlMoney() {
		// TODO Auto-generated method stub

	}

	@Override
	public void checkBalance() {
		// TODO Auto-generated method stub

	}

}
