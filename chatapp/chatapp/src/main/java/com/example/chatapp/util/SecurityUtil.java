package com.example.chatapp.util;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtil {

    public static String getCurrentUsername()
    {
        Authentication auth= SecurityContextHolder.getContext().getAuthentication();

        return auth.getName();
    }
}
