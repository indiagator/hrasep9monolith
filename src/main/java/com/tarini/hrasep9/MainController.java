package com.tarini.hrasep9;

import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Optional;

@Controller
public class MainController {

    private static final Logger logger = LoggerFactory.getLogger(MainController.class);


    @Autowired
    ProfileRepository profileRepository;

    @Autowired
    CredentialRepository credentialRepository;

    @GetMapping("/")
    String landingpage()
    {
        return "landingpage";
    }

    @GetMapping("/admin")
    String adminpage(Model model)
    {
        List<Profile> profiles =  profileRepository.findAll();
        model.addAttribute("profiles", profiles);
        return "admin";
    }

    @GetMapping("/profile")
    String profile(HttpSession session,
                   Model model)
    {
        String principal = session.getAttribute("principal").toString();
        String phone = session.getAttribute("phone").toString();

        // SET PROFILE ATTRIBUTES HERE!
        Optional<Profile> profile = profileRepository.findById(principal);

        if(session.getAttribute("principal") == null)
        {
            logger.info("NO JSSESSION COOKIE FOUND");
            return "landingpage";
        }
        else
        {
            logger.info("JSSESSION COOKIE FOUND");

            if (profile.isPresent()) {
                model.addAttribute("profile", "not null");
                model.addAttribute("phoneNumber", profile.get().getPrimaryphone());
                model.addAttribute("email", profile.get().getEmail());
                model.addAttribute("firstname", profile.get().getFirstname());
                model.addAttribute("lastname", profile.get().getLastname());
                model.addAttribute("middlename", profile.get().getMiddlename());
                model.addAttribute("personalmessage", profile.get().getPersonalMessage());
                model.addAttribute("bio", profile.get().getBio());
                model.addAttribute("country", profile.get().getCountry());
                model.addAttribute("region", profile.get().getRegion());
                model.addAttribute("city", profile.get().getCity());
                model.addAttribute("gender", profile.get().getGender());
                model.addAttribute("roles", List.of(profile.get().getRole()));
                model.addAttribute("role", profile.get().getRole());
                // Add any other Profile fields here as neededs
            }
            else
            {
                model.addAttribute("profile", null);
                model.addAttribute("phoneNumber", phone);
            }

            return "profile";
        }

    }

}
