package com.example.epoll;

public class EpollServerConfig {
    private final int workerCount;
    private final int backlog;

    public EpollServerConfig(int workerCount, int backlog) {
        this.workerCount = workerCount;
        this.backlog = backlog;
    }

    public int getWorkerCount() {
        return workerCount;
    }

    public int getBacklog() {
        return backlog;
    }
}