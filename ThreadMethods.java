class MyThread extends Thread
{
	public MyThread(String str)
	{
		super(str);
	}
  public void run() 
	{
	   //do nothing
  }
}		
public class ThreadMethods
{
	public static void main( String[] args)
	{
		Thread t = new MyThread("IMCA");
		System.out.println(t);
		t.start();
		System.out.println("Thread name = " + t.getName());
		System.out.println("Priority = " + t.getPriority());
		if(t.isAlive())
			System.out.println("Thread is alive");
		else
			System.out.println("Thread is not alive");
		t.setName("NewName");
		t.setPriority(Thread.MIN_PRIORITY);
		System.out.println("New Thread name = " + t.getName());
		System.out.println("New Priority = " + t.getPriority());
	} 
}	 

