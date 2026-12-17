package com.example.epoll.eventloop;

import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http.HttpRequest;

public class NetworkHandler {
    public void handleRequest(ChannelHandlerContext ctx, HttpRequest request) {
        // Handle HTTP request
        System.out.println("Handling request: " + request);
    }
}