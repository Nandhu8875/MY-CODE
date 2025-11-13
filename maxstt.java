public class maxstt {
  static final  int max_size=30;
   static int rear=-1;
   static int[]arr;
   public static class quw{
    quw(){
     arr=new int[max_size];
        rear=-1;

    }

    void enqueue(int val)
    {
        if(rear==max_size-1)
         throw new IndexOutOfBoundsException("Size is full of an array");
         arr[++rear]=val;
    }
    int dqueue(){
        if(rear==-1)
        throw new IndexOutOfBoundsException("array is empty");
       int  temp=arr[0];
        for(int i=0;i<=rear;i++)
        {
            arr[i]=arr[i+1];
        }   ///////894   89   
        rear--;
        return temp;
    }

    void display()
    {
        for(int i=0;i<=rear;i++)
        {
            System.out.println(arr[i]);
        }
    }
   }

   public static void main(String[] args) {
quw q =new quw();
q.enqueue(8);
q.enqueue(9);
q.enqueue(4);
q.enqueue(99);


q.dqueue();
q.dqueue();
q.dqueue();

q.dqueue();
q.dqueue();




q.display();
   }
}
