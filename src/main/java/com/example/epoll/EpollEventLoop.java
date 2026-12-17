package com.example.epoll;

import io.netty.channel.EventLoopGroup;
import io.netty.channel.epoll.EpollEventLoopGroup;

public class EpollEventLoop extends EpollEventLoopGroup {
    public EpollEventLoop(int nThreads) {
        super(nThreads);
    }
}