package com.letslearn.event_listner.listners;

import com.letslearn.event_listner.event.MyCustomEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * EVENT LISTENER CLASS
 *
 * PURPOSE:
 * This class listens for MyCustomEvent events published inside
 * the same Spring application context.
 *
 * HOW IT WORKS:
 * - Spring scans this class because of @Component
 * - The method marked with @EventListener is automatically registered
 * - Whenever MyCustomEvent is published, Spring calls this method
 *
 * FLOW:
 * Controller → Publisher → MyCustomEvent published → This listener executes
 *
 * INTERVIEW POINT:
 * @EventListener is a simpler alternative to implementing
 * ApplicationListener<MyCustomEvent>. Spring supports both approaches. [web:45][web:59]
 *
 * IMPORTANT:
 * By default, Spring event listeners are synchronous,
 * which means the publisher thread waits until this listener finishes. [web:45][web:66]
 */
@Component
public class MyEventListener {

    /**
     * EVENT HANDLER METHOD
     *
     * This method is automatically invoked by Spring whenever
     * a MyCustomEvent object is published.
     *
     * PARAMETER MATCHING RULE:
     * The method parameter type decides which event this listener handles.
     * Since the parameter is MyCustomEvent, this listener only reacts to that event. [web:59]
     *
     * @param myCustomEvent the event object published by the event publisher
     */
    @EventListener
    public void handleEvent(MyCustomEvent myCustomEvent){
        // Read custom payload from event object and process it
        System.out.println("Received event : " + myCustomEvent.getMessage());

        // In real projects, listener logic can be:
        // - send email
        // - write audit logs
        // - trigger notifications
        // - update cache
        // - call another internal service
    }
}