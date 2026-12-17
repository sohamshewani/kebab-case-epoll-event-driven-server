package com.example.epoll;

import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.socket.SocketChannel;

public class EpollServerSocketChannel extends ChannelInitializer<SocketChannel> {
    private final EpollServerConfig config;

    public EpollServerSocketChannel(EpollServerConfig config) {
        this.config = config;
    }

    @Override
    protected void initChannel(SocketChannel ch) throws Exception {
        ChannelPipeline pipeline = ch.pipeline();
        pipeline.addLast(new EpollHandler());
    }
}