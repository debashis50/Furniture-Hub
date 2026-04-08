package Classes;

import java.io.*;
import java.lang.*;
import java.util.*;
class Account{
	private int customerId;
	private String org;
	private String accountNo;
	
	public Account(int customerId,String org, String accountNo){
		this.customerId=customerId;
		this.org=org;
		this.accountNo=accountNo;
	}
	
	public int getcustomerId()
	{
		return customerId;
	}
	
}



