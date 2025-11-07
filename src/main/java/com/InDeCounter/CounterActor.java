package com.InDeCounter;

import akka.actor.AbstractActor;
import akka.actor.Props;

public class CounterActor extends AbstractActor {

	private int counter;

	public CounterActor() {
		this.counter = 0;
	}

	@Override
	public Receive createReceive() {
		return receiveBuilder()
				.match(IncrementMessage.class, this::addMessage)
				.match(DecrementMessage.class, this::subMessage)
				.build();
		
	}

	void addMessage(IncrementMessage msg) {
		++counter;
		System.out.println("Counter increased to " + counter);
	}
	
	void subMessage(DecrementMessage msg) {
		--counter;
		System.out.println("Counter decreased to " + counter);
	}
	
	static Props props() {
		return Props.create(CounterActor.class);
	}

}
