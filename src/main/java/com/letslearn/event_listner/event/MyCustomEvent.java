package com.letslearn.event_listner.event;

import org.springframework.context.ApplicationEvent;

/**
 * CUSTOM SPRING EVENT
 *
 * PURPOSE:
 * This class represents a custom event object that can be published
 * inside the Spring application context.
 *
 * INTERVIEW UNDERSTANDING:
 * - Publisher creates this event object
 * - Spring ApplicationEventPublisher publishes it
 * - Listener listens to this event type and handles it
 *
 * FLOW:
 * Controller → Publisher → MyCustomEvent → Listener
 *
 * WHY EXTEND ApplicationEvent?
 * Traditionally, custom Spring events were created by extending
 * ApplicationEvent so Spring can treat them as framework events.
 *
 * NOTE:
 * Since Spring 4.2, extending ApplicationEvent is no longer mandatory;
 * any plain object can also be published as an event, but extending
 * ApplicationEvent is still commonly used for learning/demo clarity. [web:45][web:57]
 */
public class MyCustomEvent extends ApplicationEvent {

    /**
     * Custom payload carried by the event.
     *
     * In this example, we are sending a simple message,
     * but in real projects this can contain orderId, userId,
     * email, status, audit info, etc.
     */
    private final String message;

    /**
     * EVENT CONSTRUCTOR
     *
     * @param source  object that published the event
     *                Usually 'this' from the publisher class
     * @param message business data carried by this event
     *
     * IMPORTANT:
     * super(source) initializes the parent ApplicationEvent class.
     * Spring uses this source object as metadata about where the event came from. [web:45][web:58]
     */
    public MyCustomEvent(Object source, String message) {
        super(source);      // Mandatory call to parent constructor
        this.message = message; // Store custom event data
    }

    /**
     * Getter used by event listeners to read the message payload.
     *
     * Example in listener:
     * event.getMessage()
     */
    public String getMessage() {
        return message;
    }
}