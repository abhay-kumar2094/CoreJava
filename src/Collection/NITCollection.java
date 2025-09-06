package Collection;
import java.util.Arrays;
import java.util.*;
//import java.lang.StringBuilder;
public class NITCollection {
	
	Object[] objArray=new Object[10];
	
	private int elementcount=0;
	//operation 1:-add elements in the object array
	public void add(Object obj) {
		if(elementcount==objArray.length) {
		increaseCapacity();
		}
		objArray[elementcount]=obj;
		elementcount++;
	}
	//operation 2:- increase the capacity
	 private void increaseCapacity() {
		int nextCapacity=objArray.length*2; 																																													int newCapacity=objArray.length*2;
		
		Object[] nextArray=new Object[nextCapacity];
		for(int i=0;i<objArray.length;i++) {
			nextArray[i]=objArray[i];
		}
		objArray=nextArray;
	}
	 //operation 3:-count the stored elements in the object arrays
	 public int size() {
		 return elementcount;
	 }
	 //operation 4:-find the capacity of the array object means how many object this collection can hold
	 public int capacity() {
		 return objArray.length;
	 }
	 //operation 5:-Displaying the stored object in collection
	// @Override
		/*
		 * public String toString() { return Arrays.toString(objArray); }
		 */
	 
	 //custom logic for displaying the stored objects in object[]
	 
//	 public String toString() {
//		StringBuffer sb=new StringBuffer();
//		sb.append("[");
//		for(int i=0;i<=size();i++) {
//			sb.append(objArray[i]);
//			sb.append(",");
//		}
//		int start=sb.lastIndexOf(",");
//		if(start!=-1) {
//			sb.delete(start, start+2);
//		}
//		sb.append("]");
//		return sb.toString();
	 public String toString() {
	 StringBuilder elementData=new StringBuilder();
	 if(elementcount==0) {
		 return "[]";
	 }
	 elementData.append("[");
	 
	 for(int i=0;i<size();i++) {
		 elementData.append(objArray[i]);
		 elementData.append(", ");
	 }
	 int start= elementData.lastIndexOf(", ");
	 int end=start+2;
	 elementData.delete(start, end);
	 elementData.append("]");
	 
	 return elementData.toString();
	 }
//	 }
	 //operation 6:-retrieving object from array object
	 public Object get(int index) {
		if(index<0 ||index>=size()) {
			throw new IndexOutOfBoundsException();
		}
		 return objArray[index];
	 }
	 //operation 7:-replace method for replace the existing object with new one object/String/char
	 public void replace(int index ,Object obj) {
		if(index<0 || index> size()) {
			throw new IndexOutOfBoundsException();
		}
		objArray[index]=obj; 
		}
	 //operation 8:-removing existing object from collection
	 public void remove(int index) {
		 
	 if(index<0 || index>size()) {
		 throw new ArrayIndexOutOfBoundsException(""+index);
	 }
	 	while(index < size()-1) {
	 		objArray[index]=objArray[index+1];
	 		index++;
	 	}
	/* for(int i=index;i<size()-1;i++) {
		 objArray[index]=objArray[index+1];
		 index++;
	 }*/
	 	objArray[index]=null;
	 	elementcount--;
	 }
	 
	 public boolean remove(Object obj) {
		 int index=indexOf(obj);
		 if(index == -1) 
			 return false;
		 
		 remove(index);
		 return true;
	 }
	 
	 //operation 9:-inserting object in array object
	 public void insert(int index , Object obj) {
		if(index<0 || index>size()) {
			throw new ArrayIndexOutOfBoundsException();
		}
		if(size()==capacity()) {
			increaseCapacity();
		}
		 for(int i=size()-1;i>=index;i--) {
			 objArray[i+1]=objArray[i];
		 } 
		 objArray[index]=obj;
		elementcount++;
	 }
	 //Operation 10:-searching operation 
	 //@Override
	 public boolean contains(Object obj) {
		 if(obj == null) {
			 for(int i=0;i<size();i++) {
				 if(objArray[i] == null) 
					 return true;
				 }
		 }else {
			 for(int i=0;i<size();i++) {
				 if(obj.equals(objArray[i])) 
					 return true;
				 }
			 }
		 return false;
	 }
	 //Operation 11:-finding index of objects
	 //@Override
	 public int indexOf(Object obj) {
		 if(obj == null) {
			 for(int i=0;i<size();i++) {
				 if(objArray[i]==null)
					 return i;
			 }
		 }else {
		 for(int i=0;i<elementcount;i++) {
			 if(obj.equals(objArray[i]))
				return i; 
		 }
		 }
		 return -1;
	 }
	 //Operation 12:- index of object from end
	 public int lastIndexOf(Object obj) {
		 if(obj == null) {
			 for(int i=size()-1;i>=0;i--) {
				 if(objArray[i] == null)
					 return i;
			 }
		 }else {
			 for(int i=size()-1;i>=0;i--) {
				 if(obj.equals(objArray[i]))
					 return i;
			 }
		 }
		 return -1;
	 }
	 }
	 
	 

