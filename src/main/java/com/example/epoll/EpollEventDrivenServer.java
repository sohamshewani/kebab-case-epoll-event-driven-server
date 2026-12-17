package com.example.epoll;

import java.io.IOException;

public class EpollEventDrivenServer {
    public static void main(String[] args) {
        try {
            EpollServer server = new EpollServer();
            server.start();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}