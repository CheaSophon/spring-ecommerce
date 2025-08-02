package com.simple.controller;
import com.simple.model.User;
import com.simple.service.UserService;
import jakarta.servlet.http.HttpSession; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String loginPage() {
        // In a real app, you might check if the user is already logged in
        // and redirect them to the home page if they are.
        return "login"; // Refers to templates/login.html
    }

    @PostMapping("/login") // Make sure your login form uses method="post"
    public String loginUser(@RequestParam String username, // Or email
                            @RequestParam String password,
                            HttpSession session, // Inject HttpSession
                            RedirectAttributes redirectAttributes) {

        // Simple authentication check (replace with your actual logic/service call)
        // For demo, let's assume 'admin'/'admin123' is valid
        // In reality, you'd use userService.authenticate(username, password)
        // which should compare hashed passwords.
        if (("admin".equals(username) && "admin123".equals(password)) ||
            ("user@phon.com".equals(username) && "password123".equals(password))) {

            // Successful login
            // Store user information in the session
            // In a real app, store user ID or a secure token, not the username directly
            session.setAttribute("loggedInUser", username);
            session.setAttribute("isLoggedIn", true); // Optional flag

            // Redirect to the home page
            return "redirect:/index";
        } else {
            // Failed login
            redirectAttributes.addFlashAttribute("error", "Invalid username or password");
            // Redirect back to the login page with the error message
            return "redirect:/login";
        }
    }


    @GetMapping("/register")
    public String registerPage() {
        return "register"; // Refers to templates/register.html
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam String username,
                            @RequestParam String email,
                            @RequestParam String password,
                    
                            RedirectAttributes redirectAttributes) {

        // Basic validation (should be more robust)
        if (userService.getUserByUsername(username).isPresent() ||
            userService.getUserByEmail(email).isPresent()) {
            redirectAttributes.addFlashAttribute("error", "Username or email already exists");
            return "redirect:/register";
        }

        User user = new User(username, email, password);
        // In a real app, hash the password before saving!
        // user.setPassword(passwordEncoder.encode(user.getPassword()));
        userService.saveUser(user);

        redirectAttributes.addFlashAttribute("message", "Registration successful! Please log in.");
        return "redirect:/login";
    }

    // Optional: Add a logout endpoint
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // Invalidate the user's session
        return "redirect:/"; // Redirect to home page after logout
    }
}