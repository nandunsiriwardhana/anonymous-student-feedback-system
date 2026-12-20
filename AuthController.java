package lk.sliit.feedback.controller;

import jakarta.servlet.http.HttpSession;
import lk.sliit.feedback.model.User;
import lk.sliit.feedback.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

/**
 * Authentication controller providing role-based login for Staff (Admin, Dean, LIC).
 * Enforces salted hash verification (FR24). Students do not log in (FR23).
 */
@Controller
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String showLoginPage(@RequestParam(value = "error", required = false) String error,
                                @RequestParam(value = "loggedOut", required = false) String loggedOut,
                                Model model) {
        if (error != null) {
            model.addAttribute("errorMessage", "Invalid username or password.");
        }
        if (loggedOut != null) {
            model.addAttribute("successMessage", "You have been logged out successfully.");
        }
        return "login";
    }

    @PostMapping("/login")
    public String handleLogin(@RequestParam("username") String username,
                              @RequestParam("password") String password,
                              HttpSession session,
                              Model model) {
        Optional<User> userOpt = userRepository.findByUsername(username.trim());

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (passwordEncoder.matches(password, user.getPasswordHash())) {
                session.setAttribute("currentUser", user);
                session.setAttribute("userRole", user.getRoleName());
                session.setAttribute("userFullName", user.getFullName());

                switch (user.getRoleName()) {
                    case "ADMIN":
                        return "redirect:/admin";
                    case "DEAN":
                        return "redirect:/dean";
                    case "LIC":
                        return "redirect:/lic";
                    default:
                        return "redirect:/";
                }
            }
        }

        model.addAttribute("errorMessage", "Invalid username or password.");
        return "login";
    }

    @GetMapping("/logout")
    public String handleLogout(HttpSession session) {
        session.invalidate();
        return "redirect:/login?loggedOut=true";
    }
}
