package com.echo;
import akka.actor.AbstractActor;
import akka.actor.ActorRef;
import akka.actor.Props;

public class EchoClientActor extends AbstractActor {

    private final ActorRef server;

    public EchoClientActor(ActorRef server) {
        this.server = server;
    }

    public static Props props(ActorRef server) {
        return Props.create(EchoClientActor.class, () -> new EchoClientActor(server));
    }

    @Override
    public Receive createReceive() {
        return receiveBuilder()
            // 接收server的echo信息
            .match(String.class, msg -> System.out.println("[Client] received: " + msg))

            // 等待 Trigger，收到后才开始发消息
            .match(TriggerMsg.class, trigger -> {
                System.out.println("[Client] Trigger received! Start sending messages...");
                server.tell(new TextMsg("Hi"), self());
                server.tell(new TextMsg("Buongiorno"), self());
                server.tell(new TextMsg("Vorrei un cappuccino"), self());
                server.tell(new SleepMsg(), self());
                server.tell(new TextMsg("Ciao"), self());
                server.tell(new TextMsg("CiaoCiao"), self());
                server.tell(new TextMsg("Quello che è successo?"), self());
                server.tell(new WakeupMsg(), self());
                server.tell(new TextMsg("Che cazzo! "), self());
                server.tell(new TextMsg("Scusa mi"), self());
            })
            .build();
    }
}