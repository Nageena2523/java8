package functional;


import java.util.Collections;
import java.util.Comparator;

public class BasedonId implements Comparator<Products>{
	
	
Collections.sort (list, new Comparator<Products>() {

	    @Override
	    public int compare(Products o1, Products o2) {
	        return Integer.compare(o1.getId(), o2.getId());
	    }
	 
	});

	
	
	

}
}

