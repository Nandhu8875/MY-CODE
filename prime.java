public class prime {
    public static void main(String[] args)
    {
        int n=5;
         int count=0;
        for(int i=2;i<=n;i++)
        {
            for(int j=2;j<=n/2;j++)
            {
                if(i%j==0)
                {
                    count++;
                    break;
                }

            }
            if(count==0)
            {
           System.out.print(i);
            }
        }
    }
    
}
