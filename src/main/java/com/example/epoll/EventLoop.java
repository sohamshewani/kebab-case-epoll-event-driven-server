package com.example.epoll;

import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.EventLoopGroup;

public class EventLoop extends EpollEventLoop {
    public EventLoop(int nThreads) {
        super(nThreads);
    }

    @Override
    protected void initChannel(io.netty.channel.Channel ch) throws Exception {
        ChannelPipeline pipeline = ch.pipeline();
        pipeline.addLast(new EpollHandler());
    }
}