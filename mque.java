public class mque {
  public static  class linkdqeq{
         class Node{
            int data;
            Node next;
            Node(int val)
            {
              data=val;
              next=null;
            }
            
         }
         Node front,rear;

         linkdqeq()
         {
            front =null;
            rear =null;
         }
         public void enqueue(int val)
         {
               Node new_node=new Node(val);
               if(front==null)
               {
                front =rear=new_node;
               }
               else{
                rear.next=new_node;
                rear=new_node;
               }
         }
         public int dequeue(){
           int  temp=front.data;
           if(front==null)
           throw new IndexOutOfBoundsException("it is Empty");
           front=front.next;
           if(front==null)
           rear=null;
           return temp;
       
         }

         public void display()
         {
           Node temp=front;
            while(temp!=null)
            {
                System.out.println(temp.data);
                temp=temp.next;
            }
         }
    }
    public static void main(String[] args) {
        linkdqeq q =new linkdqeq();
        q.enqueue(6);
           q.enqueue(5);
              q.enqueue(55);
              q.dequeue()
        q.display();

    }
    
}
