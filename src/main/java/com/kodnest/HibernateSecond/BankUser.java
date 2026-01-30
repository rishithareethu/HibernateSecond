package com.kodnest.HibernateSecond;

import java.util.Objects;

import com.kodnest.HibernateSecond.BankUser;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="BankUser")
public class BankUser {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int uid;
	
	@Column
	String uname;
	@Column
	String uemail;
	@Column
	int uphone;
	@Column
	int accountnumber;
	@Column
	String password;
	@Column
	int amount;
	
	public BankUser() {
		
	}

	public BankUser(String uname, String uemail, int uphone, int accountnumber, String password, int amount) {
		super();
		this.uname = uname;
		this.uemail = uemail;
		this.uphone = uphone;
		this.accountnumber = accountnumber;
		this.password = password;
		this.amount = amount;
	}

	public String getUname() {
		return uname;
	}

	public void setUname(String uname) {
		this.uname = uname;
	}

	public String getUemail() {
		return uemail;
	}

	public void setUemail(String uemail) {
		this.uemail = uemail;
	}

	public int getUphone() {
		return uphone;
	}

	public void setUphone(int uphone) {
		this.uphone = uphone;
	}

	public int getAccountnumber() {
		return accountnumber;
	}

	public void setAccountnumber(int accountnumber) {
		this.accountnumber = accountnumber;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public int getAmount() {
		return amount;
	}

	public void setAmount(int amount) {
		this.amount = amount;
	}

	@Override
	public String toString() {
		return "BankUser [uname=" + uname + ", uemail=" + uemail + ", uphone=" + uphone + ", accountnumber="
				+ accountnumber + ", password=" + password + ", amount=" + amount + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(accountnumber, amount, password, uemail, uname, uphone);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null) {
			return false;
		}
		if (getClass() != obj.getClass()) {
			return false;
		}
		BankUser other = (BankUser) obj;
		return accountnumber == other.accountnumber && amount == other.amount
				&& Objects.equals(password, other.password) && Objects.equals(uemail, other.uemail)
				&& Objects.equals(uname, other.uname) && uphone == other.uphone;
	}
}
