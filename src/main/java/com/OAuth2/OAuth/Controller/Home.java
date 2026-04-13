package com.OAuth2.OAuth.Controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Home {

    @GetMapping("/")
    public String home(){
        return "Home page" +
               // "<p><a href=\"/oauth2/authorization/google\">Login with Google</a></p>\n";
                "<br/><a href=\"/signup\">Signup</a>"+

                "<br/><a href=\"/aboutus\">About us</a>"+
                "<br/><a href=\"/contactus\">Contact us</a>"+
                "<br/><a href=\"/wishlist\">Wishlist</a>"+
                "<br/><a href=\"/cart\">cart</a>";

    }


    @GetMapping("/signup")
    public String signup(){
        return "<p><a href=\"/oauth2/authorization/google\">Continue with Google</a></p>\n" +
                "<p>=====================================</p>"+
                "<form action=\"/signup\" method=\"post\">"  +
                "<label>Email:</label><br/>"+
                "<input type=\"email\" name=\"email\" placeholder=\"enter your email\" required><br/>"+
                "<label>Password:</label><br/>"+
                "<input type=\"password\" name=\"password\" placeholder=\"enter password\" required><br/>"+
                "<label>Confirm Password:</label><br/>"+
                "<input type=\"password\" name=\"confirm\" placeholder=\"re-enter password\" required><br/>"+
                "<input type=\"submit\" value=\"signup\">"+
                "</form>";

    }

    @GetMapping("/aboutus")
    public String aboutus(){
        return "<h2> About Us </h2>"+
                "<p>\n" +
                "        Welcome to <b>Suyochi Robotics</b> We are dedicated to delivering \n" +
                "        high-quality <b>Drone</b> products that empower <b>Farming</b> and individuals.\n" +
                "    </p>\n" +
                "\n" +
                "    <p>\n" +
                "        Founded with a passion for innovation, our team specializes in development of <b>Drones</b>. \n" +
                "        We believe in creating products \n" +
                "        that are not only functional but also user-friendly and scalable.\n" +
                "    </p>\n" +
                "\n" +
                "    <p>\n" +
                "        Our mission is to provide reliable, efficient, and creative solutions that help \n" +
                "        our clients stay ahead compared to others in <b>Farming</b>.\n" +
                "    </p>\n" +
                "    <p>\n" +
                "        Thank you for choosing us as your trusted partner!\n" +
                "    </p>";

    }



    @GetMapping("/contactus")
    public String contactus(){
        return "<p><span class=\"label\">Address:</span><br>\n" +
                "            No.37/38, Mallappa Layout, Seeghalli,<br>\n" +
                "            K.R. Puram, Bangalore, Karnataka - 560049, India\n" +
                "        </p>\n" +
                "\n" +
                "        <p><span class=\"label\">Email:</span><br>\n" +
                "            suyochi0623@gmail.com\n" +
                "        </p>\n" +
                "\n" +
                "        <p><span class=\"label\">Phone:</span><br>\n" +
                "            +91-987654321\n" +
                "        </p>";
    }


    @GetMapping("/wishlist")
    public String wishlist(){
        return "wishlist page \n"+
                "<a href=\"/\">Home</a>";
    }

    @GetMapping("/cart")
    public String cart(){
        return "Cart page \n"+
                "<a href=\"/\">Home</a>";
    }



//    @PostMapping("/signup")
//    public String signupHandler(
//            @RequestParam String email,
//            @RequestParam String password,
//            @RequestParam String confirm) {
//
//        if (!password.equals(confirm)) {
//            return "Passwords do not match " +
//                    "<a href=\"/signup\">Go Back</a>";
//        }
//        return "User registered successfully! " +
//                "<a href=\"/userdetails\">User details</a>";
//    }



    @GetMapping("/userdetails")
    public String userDetails(@AuthenticationPrincipal OAuth2User user){
        String username=user.getAttribute("name");
        String email=user.getAttribute("email");
        String givenName=user.getAttribute("given_name");
        String lastname=user.getAttribute("family_name");
        String sub_id=user.getAttribute("sub");

        return "<html><body>" +"<a href=\"/\">Home</a>\n"+"<a href=\"/wishlist\">Wishlist</a>\n"+"<a href=\"/cart\">Cart</a>\n"+
                "<h1>User details/Dashboard</h1>"+username+"</br>"+email+"</br>"+givenName+
                "</br>"+lastname+"</br>"+sub_id+"</br>"+"<h3><form action=\"/logout\" method=\"post\">\n" +
                "                <input type=\"hidden\" name=\"_csrf.parameterName\" value=\"${_csrf.token}\"/>\n" +
                "                <button type=\"submit\">Logout</button>\n" +
                "            </form></h3>"+
                "</body></html>";
    }


}
