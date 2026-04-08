package Classes;
class PaymentOperation{
	private Account []ac=new Account[100];
	
	public void InsertAccount(Account A)
	{
		for(int i=0;i<ac.length;i++)
		{
			if(ac[i]==null)
			{
				ac[i]=A;
				break;
			}
		}
	}
	
	public boolean search(int cId)
	{
		boolean c=false;
		for(int i=0;i<100;i++)
		{
			if(cId==ac[i].getcustomerId())
			{
				c=true;
			}
			else{
				c=false;
			}
		}
		return c;
	}
	
	
}