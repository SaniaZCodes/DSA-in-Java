/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Stack;

class Node<T>
{
    T data;
    Node<T> next;
    
    Node(T value)
    {
        this.data=value;
        this.next=null;
    }
}
public class LinkedListStack<T>
{
    private Node<T> top=null;
    private int size=0;
    
    public boolean isEmpty()
    {
        return top==null;
    }
    
    
    public void push(T value)
    {
        Node<T> n= new Node<T>(value);
        
        n.next=top;
        top=n;
        size++;
    }
    
    
    public T pop()
    {
        if(isEmpty())
        {
            System.out.println("Stack underflow.");
            return null;
        }
        T value=top.data;
        top=top.next;
        size--;
        return value;
    }
    
    
    public T peek()
    {
        if(isEmpty())
        {
            return null;
        }
        return top.data;
    }
    
    
    public int size()
    {
        return size;
    }
    

    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Stack is empty.");
            return;
        }
        Node<T> temp=top;
        while(temp!=null)
        {
            System.out.print(" "+temp.data+" ");
            temp=temp.next;
        }
    }
}