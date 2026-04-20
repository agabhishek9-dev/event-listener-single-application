package com.letslearn.event_listner.publisher;

import com.letslearn.event_listner.event.MyCustomEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

/**
 * EVENT PUBLISHER CLASS
 *
 * PURPOSE:
 * This class is responsible for creating and publishing custom events
 * to the Spring application context.
 *
 * HOW IT WORKS:
 * 1. Injects Spring's ApplicationEventPublisher (provided by ApplicationContext)
 * 2. Creates MyCustomEvent object with 'this' as source + custom message
 * 3. Calls publishEvent() → Spring delivers to all matching listeners
 *
 * FLOW:
 * Controller calls → this class → Spring Event Bus → MyEventListener
 *
 * INTERVIEW KEY POINT:
 * Publisher doesn't know about listeners - achieves loose coupling!
 * Any number of listeners can be added/removed without changing publisher. [web:45]
 */
@Service
public class MyEventPublisher {

    /**
     * Spring's built-in event publishing mechanism.
     * Available in any Spring-managed bean via injection.
     *
     * WHY @Autowired? ApplicationContext automatically provides this.
     */
    @Autowired
    private ApplicationEventPublisher eventPublisher;

    /**
     * PUBLIC API - Called from Controller
     *
     * Creates MyCustomEvent and publishes it to Spring context.
     * All @EventListener(MyCustomEvent.class) methods execute automatically.
     *
     * @param msg business data to carry in event payload
     */
    public void publishEvent(String msg){
        // Create event object: source=this (publisher), payload=msg
        MyCustomEvent event = new MyCustomEvent(this, msg);

        // Spring finds all listeners for MyCustomEvent type and calls them
        eventPublisher.publishEvent(event);

        // Publisher continues - doesn't wait for listeners (synchronous by default)
    }
}