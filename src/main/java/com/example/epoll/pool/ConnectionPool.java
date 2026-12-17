package com.example.epoll.pool;

import java.util.concurrent.ConcurrentLinkedQueue;

public class ConnectionPool {
    private final ConcurrentLinkedQueue<Connection> connections = new ConcurrentLinkedQueue<>();

    public void addConnection(Connection connection) {
        connections.add(connection);
    }

    public Connection getConnection() {
        return connections.poll();
    }

    public void recycleConnection(Connection connection) {
        connections.offer(connection);
    }
}