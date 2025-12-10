class MyThread extends Thread
{
	String message;
	MyThread(String message)
	{
		this.message = message;
	}
	public void run()
	{
		try
		{
			for(int i=1; i<=5; i++)
			{
				System.out.println(message + "-" + i);
				Thread.sleep(2000); //sleep for 2 seconds
			}
		}
		catch(InterruptedException ie) { }
	}
}
public class ThreadDemoWithSleep
{
	public static void main(String[] args)
	{
		MyThread t = new MyThread("Hello");
		t.start();
	} 
}	 

