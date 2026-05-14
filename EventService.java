package lab11;

import java.util.List;

public class EventService {
    private EventDAO dao;

    public EventService(EventDAO dao) {
        this.dao = dao;
    }

    public void addEvent(lab11.Event event) { dao.add(event); }
    public List<Event> getEvents() { return dao.getAll(); }
    public void updateEvent(lab11.Event event) { dao.update(event); }
    public void deleteEvent(lab11.Event event) { dao.delete(event); }
}
