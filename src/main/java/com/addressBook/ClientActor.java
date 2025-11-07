package com.addressBook;

import akka.actor.AbstractActor;
import akka.actor.ActorRef;

public class ClientActor extends AbstractActor {
    private final ActorRef server; // 服务器 actor 的引用

    public ClientActor(ActorRef server) {
        this.server = server;
    }

    @Override
    public Receive createReceive() {
        return receiveBuilder()
            .match(String.class, msg -> {
                System.out.println("Server replied: " + msg);
            })
            .build();
    }

    // 向服务器发送消息
    public void put(String name, String email) {
        server.tell(new PutMsg(name, email), getSelf());
    }

    public void get(String name) {
        server.tell(new GetMsg(name), getSelf());
    }
}
