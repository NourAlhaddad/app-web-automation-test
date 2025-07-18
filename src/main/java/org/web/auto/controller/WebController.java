package org.web.auto.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.web.auto.model.Account;
import org.web.auto.service.AccountService;

@Controller
public class WebController {

    private final AccountService service;

    public WebController(AccountService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("accounts", service.getAllAccounts());
        return "index";
    }

    @GetMapping("/add")
    public String addAccountForm(Model model) {
        model.addAttribute("account", new Account());
        return "add-account";
    }

    @PostMapping("/add")
    public String addAccountSubmit(@ModelAttribute Account account) {
        service.addAccount(account);
        return "redirect:/";
    }
}
