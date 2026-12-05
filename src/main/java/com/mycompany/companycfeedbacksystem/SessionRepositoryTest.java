
package com.mycompany.companycfeedbacksystem;

import com.mycompany.model.FeedbackSession;
import com.mycompany.service.SessionService;

import java.util.Optional;

public class SessionRepositoryTest {

    public static void main(String[] args) {

        SessionService service = new SessionService();

        // Retrieve an existing feedback session
        Optional<FeedbackSession> result =
                service.getSession("FSTEST01");

        if (result.isPresent()) {

            FeedbackSession session = result.get();

            System.out.println("Session retrieved through service!");
            System.out.println("Session ID: " + session.getSessionId());
            System.out.println("Module ID: " + session.getModuleId());
            System.out.println("Semester ID: " + session.getSemesterId());
            System.out.println("Start Date: " + session.getStartDate());
            System.out.println("End Date: " + session.getEndDate());
            System.out.println("Status: " + session.getSessionStatus());
            System.out.println("Minimum Responses: "
                    + session.getMinimumResponses());

        } else {
            System.out.println("Session not found.");
        }
    }
}
