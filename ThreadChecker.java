public class ThreadChecker
{
	public static void main(String[] args)
	{
	    Thread[] threads = new Thread[1000];

	    for(int i = 0; i < 1000; i++)
	    {
	        threads[i] = new Thread(new Runnable()
	        {
	        	public void run()
	        	{
	        		long total = 0;
	            	for (int j = 1; j <= 1_000_000; j++)
	            	{
	                    total += j;
	                    zdfzdsf
	                }
	            }
	        });
	    }
	}

}
