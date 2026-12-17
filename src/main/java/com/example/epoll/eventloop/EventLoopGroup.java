package com.example.epoll.eventloop;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class EventLoopGroup {
    private final AtomicInteger nextIndex = new AtomicInteger(0);
    private final ConcurrentLinkedQueue<EventLoop> loops = new ConcurrentLinkedQueue<>();

    public EventLoop get() {
        int index = nextIndex.getAndIncrement();
        if (index >= loops.size()) {
            throw new IllegalStateException("Too many event loops requested");
        }
        return loops.element();
    }

    public void add(EventLoop loop) {
        loops.add(loop);
    }

    public int size() {
        return loops.size();
    }
}