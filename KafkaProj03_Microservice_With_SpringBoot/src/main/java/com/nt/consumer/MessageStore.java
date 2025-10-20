package com.nt.consumer;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

@Component("msgStore")
public class MessageStore {

	private List<String> messages = new ArrayList<>();

	public void addmesage(String message) {
		messages.add(message);
	}
	public List<String> showAllMessage(){
		return messages;
	}

}
