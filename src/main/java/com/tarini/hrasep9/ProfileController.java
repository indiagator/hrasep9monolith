package com.tarini.hrasep9;

import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ProfileController
{

    private static final Logger logger = LoggerFactory.getLogger(ProfileController.class);

    @Autowired
    ProfileRepository profileRepository;

    @PostMapping("/profile/update")
    String updateProfile(@ModelAttribute Profile profile,
                         HttpSession session)
    {
        profile.setUserid((String) session.getAttribute("principal"));
        profileRepository.save(profile);
        return "redirect:/profile";
    }


}
