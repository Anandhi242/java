import java.util.*;
public class POSNEGZERO
{
	public static void main(String[] args) {
	    int n=5;
	    int positive=0;
	    int negative=0;
	    int zero=0;
	    ArrayList<Integer> a = new ArrayList<>();

a.add(1);
a.add(2);
a.add(4);
a.add(5);
a.add(-5);
a.add(0);
for(int num:a)
{
	 
	        if(num>0)
	        {
	            positive++;
	        }
	        else if(num<0)
	        {
	            negative++;
	        }
	        else{
                zero++;
	        }
	        
	        
	    }
	    HashMap<String,Integer> map=new HashMap<>();
map.put("positive",positive);
map.put("negative",negative);
map.put("zero",zero);
        System.out.println(map);

	}
}

	    
	    
	    
	    
	    
	    
	    
	    
	    
	   
	  