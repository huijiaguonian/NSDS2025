package com.echo;
import akka.actor.ActorRef;
import akka.actor.ActorSystem;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        final ActorSystem system = ActorSystem.create("ActorSystem");

        ActorRef server = system.actorOf(EchoServerActor.props(), "server");
        ActorRef client = system.actorOf(EchoClientActor.props(server), "client");

        // 模拟外部触发：延迟1秒发送Trigger
        Thread.sleep(1000);
        client.tell(new TriggerMsg(), ActorRef.noSender());
    }
}