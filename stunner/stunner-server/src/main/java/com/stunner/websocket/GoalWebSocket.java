package com.stunner.websocket;

import org.springframework.stereotype.Component;

import javax.websocket.OnClose;
import javax.websocket.OnOpen;
import javax.websocket.Session;
import javax.websocket.server.ServerEndpoint;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * WebSocket endpoint for goal events.
 * Webpage clients connect to /ws/goal, and the server pushes goal events to all connected clients.
 */
@Component
@ServerEndpoint("/ws/goal")
public class GoalWebSocket {

    private static final Map<String, Session> sessionMap = new ConcurrentHashMap<>();

    @OnOpen
    public void onOpen(Session session) {
        sessionMap.put(session.getId(), session);
        System.out.println("Goal WebSocket client connected: " + session.getId());
    }

    @OnClose
    public void onClose(Session session) {
        sessionMap.remove(session.getId());
        System.out.println("Goal WebSocket client disconnected: " + session.getId());
    }

    /**
     * Broadcasts a message to all connected webpage clients.
     * Called statically by GoalController when a goal event is received.
     */
    public static void broadcast(String message) {
        Collection<Session> sessions = sessionMap.values();
        for (Session session : sessions) {
            try {
                session.getBasicRemote().sendText(message);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
