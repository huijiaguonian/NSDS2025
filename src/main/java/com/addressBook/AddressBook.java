package com.addressBook;

import java.util.HashMap;
import java.util.Map;

public class AddressBook {
	 private final Map<String, String> contacts = new HashMap<>();

	    // 添加联系人
	    public void addContact(String name, String email) {
	        contacts.put(name, email);
	    }

	    // 根据名字查找联系人邮箱
	    public String getEmail(String name) {
	        return contacts.getOrDefault(name, null);
	    }
}

