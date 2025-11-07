package com.addressBook;

import java.io.Serializable;

public class PutMsg implements Serializable {
	 public final String name;
	    public final String email;

	    public PutMsg(String name, String email) {
	        this.name = name;
	        this.email = email;
	    }
	}
