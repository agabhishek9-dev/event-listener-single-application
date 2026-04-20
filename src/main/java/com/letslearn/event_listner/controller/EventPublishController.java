package com.letslearn.event_listner.controller;

import com.letslearn.event_listner.event.MyCustomEvent;
import com.letslearn.event_listner.publisher.MyEventPublisher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/publish")
public class EventPublishController {

        /**
         * SINGLE-APPLICATION EVENT DEMO:
         *
         * This controller acts only as a trigger point.
         * When the endpoint is called, it delegates to the publisher,
         * and the publisher sends a custom Spring event inside the same application.
         *
         * FLOW:
         * Client → Controller → Publisher → Spring Event Mechanism → Listener
         *
         * This is useful to demonstrate loose coupling because the controller
         * does not directly call the listener. It only publishes an event,
         * and any matching listener can react independently.
         */

        @Autowired
        private MyEventPublisher myEventPublisher;

        @GetMapping("/msg/{message}")
        public void publishMessage(@PathVariable("message") String msg){
            myEventPublisher.publishEvent(msg);
        }

}
