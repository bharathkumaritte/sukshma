package com.sukshma.verify.controller;
import com.sukshma.verify.model.*;import com.sukshma.verify.service.PortalService;import org.springframework.security.core.annotation.AuthenticationPrincipal;import org.springframework.stereotype.Controller;import org.springframework.ui.Model;import org.springframework.web.bind.annotation.*;
@Controller public class DashboardController {
 private final PortalService service;public DashboardController(PortalService s){service=s;}
 @GetMapping("/") public String home(){return "home";}
 @GetMapping("/dashboard") public String dashboard(@AuthenticationPrincipal AppUser user,Model m){m.addAttribute("user",user);m.addAttribute("requests",service.requests(user));m.addAttribute("instruments",service.instruments(user));m.addAttribute("certificates",service.certificates(user));m.addAttribute("totalUsers",service.countUsers());m.addAttribute("totalInstruments",service.countInstruments());m.addAttribute("totalRequests",service.countRequests());m.addAttribute("pending",service.countPending());m.addAttribute("totalCertificates",service.countCertificates());return "dashboard";}
}
