package com.example.epoll;

import com.example.epoll.eventloop.EventLoop;
import com.example.epoll.eventloop.EpollServerConfig;
import com.example.epoll.eventloop.EpollWorker;
import com.example.epoll.pool.ConnectionPool;
import com.example.epoll.util.ExceptionUtil;

public class EpollWorker extends EpollEventLoop {
    private final EpollServerConfig config;
    private final ConnectionPool connectionPool;
    private final EpollHandler epollHandler;

    public EpollWorker(EventLoopGroup eventLoopGroup, EpollServerConfig config, ConnectionPool connectionPool, EpollHandler epollHandler) {
        super(config.getWorkerCount());
        this.config = config;
        this.connectionPool = connectionPool;
        this.epollHandler = epollHandler;
    }

    @Override
    protected void initChannel(io.netty.channel.Channel ch) throws Exception {
        super.initChannel(ch);
        ch.pipeline().addLast(new EpollHandler());
    }

    @Override
    public void run() {
        try {
            super.run();
        } catch (Exception e) {
            ExceptionUtil.handleException(e);
        }
    }
}