class MyThread extends Thread
{
	String message;
	MyThread(String message)
	{
		this.message = message;
	}
	public void run()
	{
		System.out.println("Current thread name = " + Thread.currentThread().getName());
		for(int i=1; i<=5; i++)
			System.out.println(message + "-" + i);
	}
}
public class MultipleThreadDemo
{
	public static void main(String[] args)
	{
		MyThread t1 = new MyThread("Hello");
MyThread t2 = new MyThread("GoodBye");
t1.start();
t2.start();
	} 
}