package org.example.grundlaeggendeopgave3.controller;

import org.example.grundlaeggendeopgave3.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserController {
    @Autowired
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/")
    public String getUsers(Model model) {
        return "login";
    }

    @PostMapping("/submit")
    public String submitForm(Model model, @RequestParam String name, @RequestParam String email) {
        userService.createUser(name, email);
        model.addAttribute("name",name);
        model.addAttribute("email",email);
        return "result";
    }

    @PostMapping("/edit")
    public String editForm(Model model, @RequestParam String name, @RequestParam String email) {
        model.addAttribute("name",name);
        model.addAttribute("email",email);
        return "edit";
    }
    @PostMapping("/update")
    public String updateUser(Model model, @RequestParam String name, @RequestParam String email, @RequestParam String oldName, @RequestParam String oldEmail) {
        userService.updateUser(oldName, oldEmail, name, email);
        model.addAttribute("name",name);
        model.addAttribute("email",email);
        return "result";
    }



}
