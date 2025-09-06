package Collection;

public class NITCollection1 {
	
	public Object[] key;
	public Object[] values;
	public int size;
	
	public NITCollection1() {
		key=new Object[10];
		values=new Object[10];
		size=0;
	}
	public void put(Object obj1,Object obj2) {
		if(size() == capacity()) {
			grow();
		}
			key[size]=obj1;
			values[size]=obj2;
			size++;
	}
	public int size() {
		return size;
	}
	public int capacity() {
		return key.length;
	}
	public void grow() {
		int newcapacity=capacity()*2;
		
		Object[] nextarraykey=new Object[newcapacity];
		Object[] nextarrayvalues=new Object[newcapacity];
		
		for(int i=0;i<size;i++) {
			nextarraykey[i]=key[i];
			nextarrayvalues[i]=values[i];
		}
		key=nextarraykey;
		values=nextarrayvalues;
		}
	@Override
	public String toString(){
	StringBuilder elementdata=new StringBuilder();
	if(size()==0) { 
			return "{}";
		}
		elementdata.append("{");
		for(int i=0;i<size;i++) {
			elementdata.append(key[i]);
			elementdata.append("=");
			elementdata.append(values[i]);
			elementdata.append(",  ");
		}
		int start=elementdata.lastIndexOf(", ");
		int end=start+2;
		elementdata.delete(start, end);
		elementdata.append("}");
		return elementdata.toString();
		}
		
}

