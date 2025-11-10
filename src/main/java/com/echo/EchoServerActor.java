package com.echo;

import akka.actor.AbstractActor;
import akka.actor.AbstractActorWithStash;
import akka.actor.ActorRef;
import akka.actor.Props;
import java.util.ArrayList;
import java.util.List;

public class EchoServerActor extends AbstractActorWithStash {
	
    public static Props props() {
        return Props.create(EchoServerActor.class);
    }

	@Override
	public Receive createReceive() {
	    return active(); // 初始为激活状态
	}
	
	//激活状态
	private Receive active() {
	    return receiveBuilder()
	    	//激活状态下收到文本信息
	        .match(TextMsg.class, msg -> {
	            sender().tell("Echo: " + msg.getText(), self());//echo回给发送方
	            System.out.println("[Server] Echo: " + msg.getText());
	        })
	        //激活状态下收到休眠信息
	        .match(SleepMsg.class, msg -> {
	            System.out.println("[Server] Going to sleep...");
	            getContext().become(sleep()); // 切换状态
	        })
	        //激活状态下收到唤醒信息，无操作
	        .match(WakeupMsg.class, msg -> {
	        	System.out.println("[Server] Already awake, ignoring WakeupMessage.");
	        })
	        .build();
	}

	//休眠状态
	private Receive sleep() {
	    return receiveBuilder()
	        .match(TextMsg.class, msg -> {
	        	//休眠状态下收到文本信息，储存到stash
	        	stash();
	            System.out.println("[Server] Sleep mode: stored but not echoing → " + msg.getText());
	        })
	        .match(SleepMsg.class, msg -> {
	        	//休眠状态下收到休眠信息，无操作
	        	System.out.println("[Server] Already sleeping, ignoring SleepMessage.");
	        })
	        .match(WakeupMsg.class, msg -> {
	        	//休眠状态下收到唤醒信息，释放出stash里面的所有信息（FIFO）
	        	unstashAll();
	            getContext().become(active()); //②切换回激活状态
	        })
	        .build();
	}
}
    
