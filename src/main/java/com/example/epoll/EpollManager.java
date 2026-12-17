package com.example.epoll;

import io.netty.channel.epoll.Epoll;

public class EpollManager {
    private final EpollChannelFactory channelFactory;

    public EpollManager() {
        channelFactory = new EpollChannelFactory();
    }

    public EpollChannelFactory getChannelFactory() {
        return channelFactory;
    }
}