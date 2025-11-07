package com.addressBook;

import akka.actor.ActorRef;
import akka.actor.ActorSystem;
import akka.actor.Props;

public class Main {
    public static void main(String[] args) {
        final ActorSystem system = ActorSystem.create("ContactSystem");

        final ActorRef server = system.actorOf(Props.create(ServerActor.class), "server");
        final ActorRef client = system.actorOf(Props.create(ClientActor.class, server), "client");

        // 添加联系人
        server.tell(new PutMsg("Alice", "alice@mail.com"), client);
        server.tell(new PutMsg("Bob", "bob@mail.com"), client);

        // 查询联系人
        server.tell(new GetMsg("Alice"), client);
        server.tell(new GetMsg("Charlie"), client);  // 不存在

        try { System.in.read(); } catch (Exception ignored) {}
        system.terminate();
    }
}

