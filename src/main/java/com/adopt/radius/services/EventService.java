package com.adopt.radius.services;

import java.util.List;

import com.adopt.radius.entity.Event;
import com.adopt.radius.helper.EventDto;

public interface EventService {
	List<Event> findAllEvents(Integer mvnoId);
	Event saveEvent(EventDto eventDto, Integer mvnoId);
	Event udpateEvent(EventDto eventDto, Integer mvnoId);
	void deleteEvent(Long eventId, Integer mvnoId);
	List<Event> findByName(String name, Integer mvnoId);
	Event findEventById(Long id, Integer mvnoId);
}
