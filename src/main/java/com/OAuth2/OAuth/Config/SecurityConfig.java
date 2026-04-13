package com.OAuth2.OAuth.Config;

import com.OAuth2.OAuth.Service.CustomOAuth2UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private CustomOAuth2UserService userservice;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http
              //  .authorizeHttpRequests(auth-> auth.anyRequest().authenticated())
             //   .oauth2Login(Customizer.withDefaults());

                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth->auth
                        .requestMatchers("/","/signup","/aboutus","/contactus").permitAll()
                        .requestMatchers("/wishlist","/cart").authenticated()
                        .anyRequest().authenticated());

                //when user clicks on wishlist or cart ,this will show options how to sign in
                //using Google or manual signup
//                http.formLogin(login -> login
//                    .loginPage("/signup")
//                    .permitAll()
//                  )

                        //this will show us the oauth login screen and options to login
                        http.oauth2Login(oauth->oauth
                                .loginPage("/signup")
                                .userInfoEndpoint(user -> user
                                        .userService(userservice)
                                )

                                .defaultSuccessUrl("/userdetails")
                        );


                  http.logout(logout -> logout
                          .logoutUrl("/logout")
                          .logoutSuccessUrl("/")
                        .invalidateHttpSession(true)
                       .clearAuthentication(true)
        );



        return http.build();
    }
}
