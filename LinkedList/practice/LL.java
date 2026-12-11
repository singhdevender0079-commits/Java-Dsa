package LinkedList.practice;

public class LL {
    int data;
 LL next;
public LL(int data){
this.data=data;
this.next=null;
 }
 public static LL head;
 public static LL tail;

//! Add First
public void addFirst(int data){
   LL newNode =new LL(data);
if (head==null) {
    head=tail=newNode;
}
newNode.next=head;
head=newNode;
}

//! Add Last
public void addLast(int data){
    LL newNode =new LL(data);
if (head==null) {
    head=tail=newNode;
    return;
}
tail.next=newNode;
tail=newNode;
}

public void removeFirst(){
    if(head==null) {
        System.out.print("Linked LIst is empty");
    }
head=head.next;
 
}
public void removeLast(){
       LL temp=head;
       int size=0;
while (temp!=null) {
    size++;
    temp=temp.next;
}
    if (head==null) {
        System.out.print("Linked LIst is empty");
    }
   LL pos=head;

 for(int i =0; i<size-2; i++){
pos=pos.next;
 }
pos.next=null;
}
public void display(){
LL temp=head;
while (temp!=null) {
    System.out.print(temp.data+" =>");
    temp=temp.next;
}
System.out.println(" " );
}

public static void main(String[] args) {
    LL ll=new LL(0);
        ll.display();
    ll.addLast(2);
        ll.display();
    ll.addLast(3);
        ll.display();
    ll.addFirst(1);
    ll.display();
    ll.removeFirst();
ll.display();
ll.removeLast();
ll.display();
}


}
