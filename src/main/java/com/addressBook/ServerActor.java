package com.addressBook;

import akka.actor.AbstractActor;
import akka.actor.ActorRef;

public class ServerActor extends AbstractActor {
	
	private final AddressBook book = new AddressBook();
	
	@Override
	public Receive createReceive() {
        return receiveBuilder()
            // 添加联系人
            .match(PutMsg.class, msg -> {
                book.addContact(msg.name, msg.email);
                System.out.println("Added: " + msg.name + " -> " + msg.email);
            })
            // 查询联系人
            .match(GetMsg.class, msg -> {
                String email = book.getEmail(msg.name);
                if (email != null)
                    getSender().tell("Email of " + msg.name + " is " + email, getSelf());
                else
                    getSender().tell("No contact found for " + msg.name, getSelf());
            })
            .build();
    }
}
