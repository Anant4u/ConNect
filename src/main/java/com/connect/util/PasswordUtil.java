package com.connect.util;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil
{

    // Convert normal password into encrypted hash
    public static String hashPassword(String password)
    {

        return BCrypt.hashpw(password, BCrypt.gensalt());
    }


    // Verify entered password with stored hash
    public static boolean checkPassword(String password, String hashedPassword)
    {

        return BCrypt.checkpw(password, hashedPassword);
    }

}
