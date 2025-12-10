class MyThread extends Thread
{
	public MyThread(String nmString)
	{super(nmString);}
	public void run()
	{
		
		System.out.println("Current thread name = " + Thread.currentThread().getName());
		for(int i=1; i<=5;i++)
			System.out.println("Message " + i);
	}
}
class ThreadTest
{
public static void main( String[] args)
	{
		MyThread t = new MyThread("IMCA");
		System.out.println(t); //display thread information
		System.out.println("Current thread name = " + Thread.currentThread().getName());
		t.start();
	} 
}	 

