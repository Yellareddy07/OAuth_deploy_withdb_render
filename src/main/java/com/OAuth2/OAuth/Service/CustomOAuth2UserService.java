package com.OAuth2.OAuth.Service;

import com.OAuth2.OAuth.Model.User;
import com.OAuth2.OAuth.Repository.Userrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    @Autowired
    private Userrepository userRepo;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest request) throws OAuth2AuthenticationException{
        System.out.println("Service triggered");


         OAuth2User oAuth2User=super.loadUser(request);
        System.out.println("All attributes: " + oAuth2User.getAttributes());

        String email=oAuth2User.getAttribute("email");
        String name=oAuth2User.getAttribute("name");

        System.out.println("Email: " + email);

        Optional<User> userexists=userRepo.findByEmail(email);

        if(userexists.isEmpty()){
            User user=new User();
            user.setEmail(email);
            user.setName(name);

            userRepo.save(user);
        }


        return oAuth2User;

    }
}
