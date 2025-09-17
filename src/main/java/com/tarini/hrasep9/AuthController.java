package com.tarini.hrasep9;

import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Optional;

@Controller
public class AuthController
{
    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);
    CredentialRepository credentialRepository;

    AuthController(CredentialRepository credentialRepository)
    {
        this.credentialRepository = credentialRepository;
    }

    @PostMapping("/signup")
    String signup(@ModelAttribute Credential credential,
                  HttpSession session)
    {
        logger.info("Reuqest for New User Signup received for phone: {}", credential.getPhone());
        Credential savedCredential =  credentialRepository.save(credential);
        logger.info("Credential saved successfully for phone: {}", credential.getPhone());

        session.setAttribute("principal", savedCredential.getId());
        session.setAttribute("phone", credential.getPhone());

        return "dashboard";
    }

    @PostMapping("/login")
    String login(@ModelAttribute Credential credential,
                 HttpSession session)
    {
        logger.info("Reuqest for User Login received for phone: {}", credential.getPhone());

        Optional<Credential> fetchedCredential = credentialRepository.findByPhone(credential.getPhone());

        if(fetchedCredential.isPresent())
        {
            if(fetchedCredential.get().getPassword().equals(credential.getPassword()))
            {
                logger.info("Password matched for phone: {}", credential.getPhone());
                logger.info("Phone number exists in the database");

                session.setAttribute("principal", fetchedCredential.get().getId());
                session.setAttribute("phone", fetchedCredential.get().getPhone());

                return "dashboard";
            }
            else
            {
                logger.info("Password mismatch for phone: {}", credential.getPhone());
                return "landingpage";
            }

        }
        else
        {
            logger.info("Phone number does not exist in the database");
            return "landingpage";
        }


    }



}
