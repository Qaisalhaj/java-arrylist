package project2;

import java.util.Arrays;

public class Arrylist <E> {
int size; 
E arr[];

public Arrylist ( int s){
arr = (E[]) new Object [s];
 size = 0;
}
public int size (){
    return size;
}
public boolean isEmpty (){
    return size == 0;
}
protected void checkindex (int i , int n) throws IndexOutOfBoundsException {
    if(i<0||i>=n)
        System.out.println("valid");
}
public E get (int i){
    checkindex(i,size);
    return arr[i];
}
    public E set(int i , E e) throws IndexOutOfBoundsException{
        checkindex(i, size);
        E temp = arr[i];
        arr[i]=e;
        return temp;
    }
    public void add(int i,E e)throws IndexOutOfBoundsException,IllegalStateException{
        checkindex(i, size +1);
        if(size==arr.length)
            resize();
            //System.out.println("Array is full");
            
                    for (int k = size -1 ; k>=i ; k--)
                       arr[k+1]=arr[k];
                    arr[i] = e;
                    size ++;
    }
    public E remove (int i) throws IndexOutOfBoundsException {
        checkindex(i, size);
        E temp = arr[i];
        for (int k = i; k < size-1; k++) 
            arr[k]= arr[k+1];
            arr[size-1]=null;
            size--;
            return temp;
    }
    public void swap (int i , int j){
    E [] temp = arr;
    temp [i] = temp[j];
    arr[j] = arr[i];
    arr[i] = temp [i];
    }
    private void resize (){
        E [] temp = (E[]) new Object [size*2];
        for (int i = 0; i < size; i++) {
            temp[i] = arr[i];
        }
        arr = temp;
    }
    public void resizearry (){
        arr = Arrays.copyOf(arr,arr.length*2);
    }

    @Override
    public String toString() {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);   
        }
        
        return "Arrylist{" + "size=" + size ;
    }
    
}
