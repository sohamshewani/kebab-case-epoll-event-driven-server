package com.example.epoll;

import org.junit.Test;

public class EpollServerTest {
    @Test
    public void testStartServer() {
        // Test case to start the server
        EpollServerConfig config = new EpollServerConfig(1, 1024);
        ConnectionPool connectionPool = new ConnectionPool();
        EpollHandler epollHandler = new EpollHandler();
        EventLoopGroup eventLoopGroup = new EventLoopGroup();
        EpollServer server = new EpollServer(eventLoopGroup, config, connectionPool, epollHandler);
        server.start();
    }
}