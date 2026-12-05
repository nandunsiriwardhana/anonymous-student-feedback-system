
package com.mycompany.service;

import com.mycompany.model.FeedbackSession;
import com.mycompany.repository.SessionRepository;

import java.util.Optional;

public class SessionService {

    private final SessionRepository sessionRepository;

    public SessionService() {
        this.sessionRepository = new SessionRepository();
    }

    public void addSession(FeedbackSession session) {
        sessionRepository.save(session);
    }

    public Optional<FeedbackSession> getSession(String sessionId) {
        return sessionRepository.findById(sessionId);
    }
}
