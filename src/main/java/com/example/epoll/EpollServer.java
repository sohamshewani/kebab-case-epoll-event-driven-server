package com.example.epoll;

import com.example.epoll.eventloop.EventLoopGroup;
import com.example.epoll.eventloop.EpollHandler;
import com.example.epoll.eventloop.EpollServerConfig;
import com.example.epoll.eventloop.EpollWorker;
import com.example.epoll.pool.ConnectionPool;
import com.example.epoll.util.ExceptionUtil;

public class EpollServer {
    private final EventLoopGroup eventLoopGroup;
    private final EpollServerConfig config;
    private final ConnectionPool connectionPool;
    private final EpollHandler epollHandler;

    public EpollServer(EventLoopGroup eventLoopGroup, EpollServerConfig config, ConnectionPool connectionPool, EpollHandler epollHandler) {
        this.eventLoopGroup = eventLoopGroup;
        this.config = config;
        this.connectionPool = connectionPool;
        this.epollHandler = epollHandler;
    }

    public void start() {
        try {
            for (int i = 0; i < config.getWorkerCount(); i++) {
                EpollWorker worker = new EpollWorker(eventLoopGroup, config, connectionPool, epollHandler);
                worker.start();
            }
        } catch (Exception e) {
            ExceptionUtil.handleException(e);
        }
    }
}