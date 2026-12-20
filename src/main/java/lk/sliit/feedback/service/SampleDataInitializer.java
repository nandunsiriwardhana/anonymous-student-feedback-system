package lk.sliit.feedback.service;

import lk.sliit.feedback.model.*;
import lk.sliit.feedback.model.Module;
import lk.sliit.feedback.model.question.*;
import lk.sliit.feedback.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Sample Data Initializer (Deliverable 8: Sample data script generating responses).
 *
 * Pre-populates:
 * 1. Default test staff accounts (Administrator, Dean, Lecturer in Charge) with salted hashes (FR24).
 * 2. Official SLIIT Feedback Form Question Set matching Version 1.3 (PDF 3).
 * 3. Exact sample dataset for "EC1022 - Electrical Systems", Lecturer "Prof. Chulantha Kulasekere",
 *    with 40 sheets, reproducing the exact percentages, charts, and verbatim comments seen in PDF 1!
 */
@Component
public class SampleDataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ModuleRepository moduleRepository;
    private final FeedbackSessionRepository sessionRepository;
    private final QuestionRepository questionRepository;
    private final AccessCodeRepository accessCodeRepository;
    private final FeedbackResponseRepository responseRepository;
    private final AdminService adminService;
    private final PasswordEncoder passwordEncoder;

    public SampleDataInitializer(UserRepository userRepository,
                                 ModuleRepository moduleRepository,
                                 FeedbackSessionRepository sessionRepository,
                                 QuestionRepository questionRepository,
                                 AccessCodeRepository accessCodeRepository,
                                 FeedbackResponseRepository responseRepository,
                                 AdminService adminService,
                                 PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.moduleRepository = moduleRepository;
        this.sessionRepository = sessionRepository;
        this.questionRepository = questionRepository;
        this.accessCodeRepository = accessCodeRepository;
        this.responseRepository = responseRepository;
        this.adminService = adminService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() > 0) {
            return; // Data already initialized
        }

        // ================= 1. SYSTEM USERS =================
        Administrator admin = new Administrator("admin", passwordEncoder.encode("admin123"),
                "Faculty Administrator", "admin@eng.sliit.lk");
        userRepository.save(admin);

        Dean dean = new Dean("dean", passwordEncoder.encode("dean123"),
                "Prof. Jagath Peiris", "dean@eng.sliit.lk", "Faculty of Engineering");
        userRepository.save(dean);

        LecturerInCharge lic = new LecturerInCharge("chulantha", passwordEncoder.encode("lic123"),
                "Prof. Chulantha Kulasekere", "chulantha.k@sliit.lk", "Electrical & Electronic Engineering");
        userRepository.save(lic);

        // ================= 2. COURSE MODULE =================
        Module module = new Module("EC1022", "Electrical Systems", 3, "Electrical and Electronic Engineering");
        module = moduleRepository.save(module);

        // ================= 3. QUESTION SET (SLIIT Form Version 1.3) =================
        List<Question> questions = new ArrayList<>();

        // General Demographic Questions
        questions.add(QuestionFactory.createQuestion(
                QuestionType.MULTIPLE_CHOICE,
                "Attendance for the module",
                "GENERAL",
                1, true,
                List.of("90%", "70-89%", "50-79%", "20-49%", "<20%")
        ));

        questions.add(QuestionFactory.createQuestion(
                QuestionType.MULTIPLE_CHOICE,
                "Expected grade in this unit",
                "GENERAL",
                2, true,
                List.of("A", "B", "C", "D", "F")
        ));

        questions.add(QuestionFactory.createQuestion(
                QuestionType.MULTIPLE_CHOICE,
                "The workload of the subject was",
                "GENERAL",
                3, true,
                List.of("Too light", "Appropriate", "Too heavy")
        ));

        // Part A - Lecturer Evaluation (1-5 Rating Scale)
        questions.add(QuestionFactory.createQuestion(
                QuestionType.RATING,
                "Explanations given by the lecturer",
                "LECTURER_PART_A",
                4, true,
                List.of(
                        "1) Explains the concepts and relates to practical aspects whenever applicable",
                        "2) Explains the concepts well but does not relate to practical aspects",
                        "3) Explanations are understandable",
                        "4) Explanations are poor but an overall idea about the concept is given",
                        "5) Explanations are poor and does not relate to the concept"
                )
        ));

        questions.add(QuestionFactory.createQuestion(
                QuestionType.RATING,
                "Conduct of sessions in an organized and well planned manner",
                "LECTURER_PART_A",
                5, true,
                List.of(
                        "1) The sessions are well organized and well planned",
                        "2) Individual sessions are well organized but have no relationship with each other",
                        "3) Sessions are organized and planned in a reasonable manner",
                        "4) Some of the sessions are organized and planned in a reasonable manner",
                        "5) Always sessions are not organized or planned"
                )
        ));

        questions.add(QuestionFactory.createQuestion(
                QuestionType.RATING,
                "Makes students interested and motivated",
                "LECTURER_PART_A",
                6, true,
                List.of(
                        "1) Became highly motivated and fascinated with the subject area",
                        "2) Became interested in the subject and was motivated to learn more",
                        "3) Created some interest in the subject and was motivated to some extent",
                        "4) Marginally motivated and created only a little interest in the subject",
                        "5) Felt frustrated with the subject; no motivation at all to learn"
                )
        ));

        questions.add(QuestionFactory.createQuestion(
                QuestionType.RATING,
                "Encourages student participation and gives effective feedback",
                "LECTURER_PART_A",
                7, true,
                List.of(
                        "1) Always encouraged me to participate and gave an effective feedback",
                        "2) Sometimes encouraged me for participation and gave an effective feedback",
                        "3) Sometimes encouraged me for participation but a poor feedback is given",
                        "4) Never encouraged me to participate but gave feedback when requested",
                        "5) Neither encouraged me to participate nor gave feedback"
                )
        ));

        questions.add(QuestionFactory.createQuestion(
                QuestionType.RATING,
                "Responds to students' questions clearly and thoroughly",
                "LECTURER_PART_A",
                8, true,
                List.of(
                        "1) Always answers student's questions in the class",
                        "2) Sometimes answers student's questions in the class",
                        "3) Does not answer student's questions in the class, but responds later",
                        "4) Sometimes answers student's questions in the class, sometimes responds later",
                        "5) Does not answer student's questions at all"
                )
        ));

        questions.add(QuestionFactory.createQuestion(
                QuestionType.RATING,
                "Allocates time for student consultation",
                "LECTURER_PART_A",
                9, true,
                List.of(
                        "1) Available during the hours indicated in the unit outline or by prior appointment",
                        "2) Available only during the hours indicated in the unit outline",
                        "3) Available by prior appointment but mostly not available during the indicated hours",
                        "4) Not available most of the time",
                        "5) Not at all available for student consultation"
                )
        ));

        questions.add(QuestionFactory.createQuestion(
                QuestionType.RATING,
                "Provides guidance about the subject and shares additional knowledge",
                "LECTURER_PART_A",
                10, true,
                List.of(
                        "1) Always shares additional knowledge and guides on improving knowledge",
                        "2) Most of the time shares additional knowledge and guides on improving knowledge",
                        "3) Once in a while shares additional knowledge and guides on improving knowledge",
                        "4) Rarely shares additional knowledge but guides on improving knowledge",
                        "5) Very rarely gives guidance and shares additional knowledge"
                )
        ));

        questions.add(QuestionFactory.createQuestion(
                QuestionType.RATING,
                "Comes to class on time",
                "LECTURER_PART_A",
                11, true,
                List.of(
                        "1) Always comes to class on time",
                        "2) Most of the time comes to class on time",
                        "3) Always comes to class within the first 15 minutes",
                        "4) Sometimes comes to class on time",
                        "5) Rarely comes to class on time"
                )
        ));

        // Part B - Lecturer Evaluation (Yes/No)
        questions.add(QuestionFactory.createQuestion(
                QuestionType.YES_NO,
                "An outline of the module sessions are given at the start of the module.",
                "LECTURER_PART_B",
                12, true, null
        ));

        questions.add(QuestionFactory.createQuestion(
                QuestionType.YES_NO,
                "Each session relates to the previous session and shows how it fits in the module.",
                "LECTURER_PART_B",
                13, true, null
        ));

        questions.add(QuestionFactory.createQuestion(
                QuestionType.YES_NO,
                "Smooth delivery and uses language that can be easily understood.",
                "LECTURER_PART_B",
                14, true, null
        ));

        questions.add(QuestionFactory.createQuestion(
                QuestionType.YES_NO,
                "Difficult to understand due to the accent.",
                "LECTURER_PART_B",
                15, true, null
        ));

        questions.add(QuestionFactory.createQuestion(
                QuestionType.YES_NO,
                "Difficult to understand as the words used are not common",
                "LECTURER_PART_B",
                16, true, null
        ));

        questions.add(QuestionFactory.createQuestion(
                QuestionType.YES_NO,
                "Difficult to follow because of the speed in speech",
                "LECTURER_PART_B",
                17, true, null
        ));

        questions.add(QuestionFactory.createQuestion(
                QuestionType.YES_NO,
                "Difficult to follow as important points are not re-iterated",
                "LECTURER_PART_B",
                18, true, null
        ));

        // Lecturer Free-Text Comments
        questions.add(QuestionFactory.createQuestion(
                QuestionType.FREE_TEXT,
                "Please write any additional comments about the lecturer",
                "LECTURER_COMMENTS",
                19, false, null
        ));

        // Module Evaluation (1-5 Rating Scale)
        questions.add(QuestionFactory.createQuestion(
                QuestionType.RATING,
                "Course materials & assignments are well prepared",
                "MODULE_RATINGS",
                20, true,
                List.of(
                        "1) Course materials are comprehensive and cover the learning objectives of the unit",
                        "2) Course materials are comprehensive but do not cover all the learning objectives",
                        "3) Course materials give an overall view and touches on the learning objectives",
                        "4) Course materials are incomplete and learning objectives are partially achieved",
                        "5) Course materials are very poor and learning objectives are not at all covered"
                )
        ));

        questions.add(QuestionFactory.createQuestion(
                QuestionType.RATING,
                "Tutorial & lab activities are relevant to the lectures",
                "MODULE_RATINGS",
                21, true,
                List.of(
                        "1) Based on concepts learnt and enhance the practical aspect of the subject",
                        "2) They are based on the concepts learnt but does not enhance practical aspects",
                        "3) Even though they are not directly relevant they are still useful",
                        "4) They are not relevant at all",
                        "5) Not applicable as the module does not have the components"
                )
        ));

        questions.add(QuestionFactory.createQuestion(
                QuestionType.RATING,
                "The software/hardware & other resources were available when needed",
                "MODULE_RATINGS",
                22, true,
                List.of(
                        "1) The resources are available when needed and updated",
                        "2) The resources are available when needed but not updated",
                        "3) The resources are available when needed but not enough",
                        "4) The resources are not available when needed",
                        "5) The resources are not available at all"
                )
        ));

        // Module Free-Text Comments
        questions.add(QuestionFactory.createQuestion(
                QuestionType.FREE_TEXT,
                "Please write any additional comments about the module",
                "MODULE_COMMENTS",
                23, false, null
        ));

        questionRepository.saveAll(questions);

        // ================= 4. FEEDBACK SESSION =================
        FeedbackSession session = new FeedbackSession(
                module, lic, "2026 Semester 1",
                LocalDate.of(2026, 1, 15),
                LocalDate.of(2026, 2, 28),
                40 // 40 enrolled students
        );
        session.setStatus(SessionStatus.OPEN);
        session = sessionRepository.save(session);

        // ================= 5. GENERATE 40 ACCESS CODES =================
        // Give some unused access codes for live testing and demonstration
        List<String> codes = adminService.generateAccessCodes(session.getId(), 45);

        // ================= 6. POPULATE 40 ANONYMOUS RESPONSES MATCHING PDF 1 =================
        // Free text verbatim comments from PDF 1 page 3 & 4:
        String[] lecturerCommentsSample = {
                "Content delivery is clear and precise",
                "He is a good lecturer",
                "He is a good lecturer",
                "Lecturer lectures in understandable way",
                "Lecture’s lectures are understandable",
                "Lectures always understandable",
                "Good",
                "Good",
                "Good",
                "It was a great experience learning under Prof. Chulantha, he made the learning experience seamless and enjoyable.",
                "No comments",
                "No comment",
                "Gives useful extra infomation that will help us when we go to the industry apart from the lecture materials",
                "No",
                "wants tutorials",
                "You made me to like this module",
                "Professor’s lecturing method always great.",
                "Very good",
                "Good",
                "Good",
                "No",
                "No",
                "Good",
                "Good",
                "Good",
                "Good",
                "Sometimes it's hard to understand because of the speed of teaching when it comes to important points",
                "👀",
                "Not wanted to rush the syllabus which makes it easy to grasp info",
                "He doesn’t care about student’s stress",
                "Good man",
                "The lecturer who shares about his experience with his past stories",
                "Satisfactory",
                "Explain well"
        };

        String[] moduleCommentsSample = {
                "Reduce theoretical content and include more time for practical",
                "Very helpfull",
                "This is good module",
                "Useful module",
                "Useful module",
                "I got motivated from this module",
                "Good",
                "Good",
                "Good",
                "It was a wonderful experience",
                "No comments",
                "No comment",
                "Easy to understand with real life examples",
                "Ok",
                "no issue",
                "Dc analysis is better. But in ac thing the theory is bit hard to understood",
                "Electrical systems is the basic module for electrical and electronics department",
                "Interesting",
                "Good",
                "Good",
                "Good",
                "No",
                "Good",
                "good",
                "Good",
                "Good",
                "Wait is heavy considering it's a three credit module, so we don't have time to work on 4 credit module like engineering design and communication and algebra",
                "😬",
                "Should be an interesting module but the short time makes it hard",
                "No",
                "The module is so interesting to study well to improve my language with new aspects",
                "Satisfactory",
                "Interesting module"
        };

        // Create 40 responses matching the distributions in PDF 1
        for (int i = 0; i < 40; i++) {
            FeedbackResponse resp = new FeedbackResponse(session.getId());
            resp.setSubmissionDate(LocalDate.of(2026, 2, 2));

            // Attendance: 68% (27) = 90%, 30% (12) = 70-89%, 3% (1) = 50-79%
            String att = (i < 27) ? "90%" : ((i < 39) ? "70-89%" : "50-79%");
            resp.addAnswer(new Answer(questions.get(0).getId(), questions.get(0).getQuestionText(), QuestionType.MULTIPLE_CHOICE, "GENERAL", att));

            // Expected Grade: 70% (28) = A, 25% (10) = B, 5% (2) = C
            String grade = (i < 28) ? "A" : ((i < 38) ? "B" : "C");
            resp.addAnswer(new Answer(questions.get(1).getId(), questions.get(1).getQuestionText(), QuestionType.MULTIPLE_CHOICE, "GENERAL", grade));

            // Workload: 5% (2) = Too light, 70% (28) = Appropriate, 25% (10) = Too heavy
            String wl = (i < 2) ? "Too light" : ((i < 30) ? "Appropriate" : "Too heavy");
            resp.addAnswer(new Answer(questions.get(2).getId(), questions.get(2).getQuestionText(), QuestionType.MULTIPLE_CHOICE, "GENERAL", wl));

            // Explanations: 73% (29) = 1, 10% (4) = 2, 13% (5) = 3, 3% (1) = 4, 3% (1) = 5
            String exp = (i < 29) ? "1" : ((i < 33) ? "2" : ((i < 38) ? "3" : ((i < 39) ? "4" : "5")));
            resp.addAnswer(new Answer(questions.get(3).getId(), questions.get(3).getQuestionText(), QuestionType.RATING, "LECTURER_PART_A", exp));

            // Conduct of Sessions: 68% (27) = 1, 10% (4) = 2, 18% (7) = 3, 5% (2) = 4
            String cond = (i < 27) ? "1" : ((i < 31) ? "2" : ((i < 38) ? "3" : "4"));
            resp.addAnswer(new Answer(questions.get(4).getId(), questions.get(4).getQuestionText(), QuestionType.RATING, "LECTURER_PART_A", cond));

            // Interested: 50% (20) = 1, 25% (10) = 2, 15% (6) = 3, 5% (2) = 4, 5% (2) = 5
            String intr = (i < 20) ? "1" : ((i < 30) ? "2" : ((i < 36) ? "3" : ((i < 38) ? "4" : "5")));
            resp.addAnswer(new Answer(questions.get(5).getId(), questions.get(5).getQuestionText(), QuestionType.RATING, "LECTURER_PART_A", intr));

            // Encourages: 63% (25) = 1, 25% (10) = 2, 3% (1) = 3, 5% (2) = 4, 5% (2) = 5
            String enc = (i < 25) ? "1" : ((i < 35) ? "2" : ((i < 36) ? "3" : ((i < 38) ? "4" : "5")));
            resp.addAnswer(new Answer(questions.get(6).getId(), questions.get(6).getQuestionText(), QuestionType.RATING, "LECTURER_PART_A", enc));

            // Responds clearly: 78% (31) = 1, 23% (9) = 2
            String respQ = (i < 31) ? "1" : "2";
            resp.addAnswer(new Answer(questions.get(7).getId(), questions.get(7).getQuestionText(), QuestionType.RATING, "LECTURER_PART_A", respQ));

            // Allocates time: 78% (31) = 1, 8% (3) = 2, 8% (3) = 3, 8% (3) = 4
            String time = (i < 31) ? "1" : ((i < 34) ? "2" : ((i < 37) ? "3" : "4"));
            resp.addAnswer(new Answer(questions.get(8).getId(), questions.get(8).getQuestionText(), QuestionType.RATING, "LECTURER_PART_A", time));

            // Provides guidance: 68% (27) = 1, 20% (8) = 2, 8% (3) = 3, 3% (1) = 4, 3% (1) = 5
            String guid = (i < 27) ? "1" : ((i < 35) ? "2" : ((i < 38) ? "3" : ((i < 39) ? "4" : "5")));
            resp.addAnswer(new Answer(questions.get(9).getId(), questions.get(9).getQuestionText(), QuestionType.RATING, "LECTURER_PART_A", guid));

            // Comes on time: 83% (33) = 1, 15% (6) = 2, 3% (1) = 3
            String timeCls = (i < 33) ? "1" : ((i < 39) ? "2" : "3");
            resp.addAnswer(new Answer(questions.get(10).getId(), questions.get(10).getQuestionText(), QuestionType.RATING, "LECTURER_PART_A", timeCls));

            // Yes/No Part B
            resp.addAnswer(new Answer(questions.get(11).getId(), questions.get(11).getQuestionText(), QuestionType.YES_NO, "LECTURER_PART_B", (i < 38) ? "Yes" : "No"));
            resp.addAnswer(new Answer(questions.get(12).getId(), questions.get(12).getQuestionText(), QuestionType.YES_NO, "LECTURER_PART_B", (i < 39) ? "Yes" : "No"));
            resp.addAnswer(new Answer(questions.get(13).getId(), questions.get(13).getQuestionText(), QuestionType.YES_NO, "LECTURER_PART_B", (i < 37) ? "Yes" : "No"));
            resp.addAnswer(new Answer(questions.get(14).getId(), questions.get(14).getQuestionText(), QuestionType.YES_NO, "LECTURER_PART_B", (i < 8) ? "Yes" : "No"));
            resp.addAnswer(new Answer(questions.get(15).getId(), questions.get(15).getQuestionText(), QuestionType.YES_NO, "LECTURER_PART_B", (i < 6) ? "Yes" : "No"));
            resp.addAnswer(new Answer(questions.get(16).getId(), questions.get(16).getQuestionText(), QuestionType.YES_NO, "LECTURER_PART_B", (i < 10) ? "Yes" : "No"));
            resp.addAnswer(new Answer(questions.get(17).getId(), questions.get(17).getQuestionText(), QuestionType.YES_NO, "LECTURER_PART_B", (i < 10) ? "Yes" : "No"));

            // Lecturer comment
            if (i < lecturerCommentsSample.length) {
                resp.addAnswer(new Answer(questions.get(18).getId(), questions.get(18).getQuestionText(), QuestionType.FREE_TEXT, "LECTURER_COMMENTS", lecturerCommentsSample[i]));
            }

            // Module Ratings:
            // Course materials: 83% (33) = 1, 10% (4) = 2, 3% (1) = 3, 3% (1) = 4, 3% (1) = 5
            String mat = (i < 33) ? "1" : ((i < 37) ? "2" : ((i < 38) ? "3" : ((i < 39) ? "4" : "5")));
            resp.addAnswer(new Answer(questions.get(19).getId(), questions.get(19).getQuestionText(), QuestionType.RATING, "MODULE_RATINGS", mat));

            // Tutorial & lab: 83% (33) = 1, 10% (4) = 2, 8% (3) = 3
            String tut = (i < 33) ? "1" : ((i < 37) ? "2" : "3");
            resp.addAnswer(new Answer(questions.get(20).getId(), questions.get(20).getQuestionText(), QuestionType.RATING, "MODULE_RATINGS", tut));

            // Software/hardware resources: 78% (31) = 1, 20% (8) = 2, 3% (1) = 4
            String res = (i < 31) ? "1" : ((i < 39) ? "2" : "4");
            resp.addAnswer(new Answer(questions.get(21).getId(), questions.get(21).getQuestionText(), QuestionType.RATING, "MODULE_RATINGS", res));

            // Module comment
            if (i < moduleCommentsSample.length) {
                resp.addAnswer(new Answer(questions.get(22).getId(), questions.get(22).getQuestionText(), QuestionType.FREE_TEXT, "MODULE_COMMENTS", moduleCommentsSample[i]));
            }

            responseRepository.save(resp);
        }

        // Mark 40 access codes as used (simulating the completed student submissions)
        List<AccessCode> sessionCodes = accessCodeRepository.findBySessionId(session.getId());
        for (int i = 0; i < 40 && i < sessionCodes.size(); i++) {
            AccessCode c = sessionCodes.get(i);
            c.setUsed(true);
            accessCodeRepository.save(c);
        }
    }
}
