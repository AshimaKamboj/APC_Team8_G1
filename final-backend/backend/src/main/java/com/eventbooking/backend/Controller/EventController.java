package com.eventbooking.backend.Controller;

import com.eventbooking.backend.Entity.Event;
import com.eventbooking.backend.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/events")
@CrossOrigin(origins = "http://localhost:3000") // React frontend
public class EventController {

    @Autowired
    private EventRepository EventRepository;

    @GetMapping
    public List<Event> getAllEvents() {
        return EventRepository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Event> getEventById(@PathVariable Long id) {
        return EventRepository.findById(id);
    }

    @PostMapping
    public Event createEvent(@RequestBody Event event) {
        return EventRepository.save(event);
    }

    @PutMapping("/{id}")
    public Event updateEvent(@PathVariable Long id, @RequestBody Event eventDetails) {
        Event event = EventRepository.findById(id).orElseThrow();
        event.setName(eventDetails.getName());
        event.setLocation(eventDetails.getLocation());
        event.setDescription(eventDetails.getDescription());
        event.setDate(eventDetails.getDate());
        event.setCapacity(eventDetails.getCapacity());
        return EventRepository.save(event);
    }

    @DeleteMapping("/{id}")
    public void deleteEvent(@PathVariable Long id) {
        EventRepository.deleteById(id);
    }
}
