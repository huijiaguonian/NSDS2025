package com.stashCounter;

import akka.actor.AbstractActor;
import akka.actor.Props;
import akka.actor.AbstractActorWithStash;

public class CounterActor extends AbstractActorWithStash {

	private int counter;
	
	@Override
	public Receive createReceive() {
	    return disabled(); // 初始计数器为0，直接跳转到第二个逻辑
	}
	
	// normally operate when counter>0
    private Receive enabled() {
        return receiveBuilder()
            .match(IncrementMessage.class, msg -> {
                counter++;
                System.out.println("[+] Counter increased to " + counter);
            })
            .match(DecrementMessage.class, msg -> {
                counter--;
                System.out.println("[-] Counter decreased to " + counter);
                if (counter == 0) {
                    System.out.println("Counter reached 0. Switching to disabled state.");
                    getContext().become(disabled());
                }
            })
            .build();
    }
	
	// stash has no queue, it is atomic
	// paused when receiving DecrementMessage on counter=0
	// put the DecrementMessage into stash
	// unstash the DecrementMessage when receiving IncrementMessage again
	// counter stays at 0 until DecrementMessage gets released
	private Receive disabled() {
        return receiveBuilder()
            .match(IncrementMessage.class, msg -> {
                counter++;
                System.out.println("[+] Counter increased to " + counter + " (was 0)");
                unstashAll();  // 恢复之前被暂存的消息
                getContext().become(enabled()); // 切换到 enabled 状态
            })
            .match(DecrementMessage.class, msg -> {
                System.out.println("[-] Counter=0, cannot decrement now. Stashing message...");
                stash(); // 暂存这条不能执行的消息
            })
            .build();
    }
	
	static Props props() {
		return Props.create(CounterActor.class);
	}

}
