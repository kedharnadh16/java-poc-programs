package com.atm;

public class atm {

	private double balance;
	private double depositeamount;
	private double withdrawamount;
	public atm() {
		super();
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public double getDepositeamount() {
		return depositeamount;
	}
	public void setDepositeamount(double depositeamount) {
		this.depositeamount = depositeamount;
	}
	public double getWithdrawamount() {
		return withdrawamount;
	}
	public void setWithdrawamount(double withdrawamount) {
		this.withdrawamount = withdrawamount;
	}
	@Override
	public String toString() {
		return "atm [balance=" + balance + ", depositeamount=" + depositeamount + ", withdrawamount=" + withdrawamount
				+ "]";
	}
	
	
	
	
}

