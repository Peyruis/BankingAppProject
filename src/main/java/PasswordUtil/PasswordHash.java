package PasswordUtil;

import org.mindrot.jbcrypt.BCrypt;
public class PasswordHash {



    // hashing
    public static String passHash(String password) {

        String salt = BCrypt.gensalt(12);

        var hashResult = BCrypt.hashpw(password,salt);

        return hashResult;

    }

    // Verify Hashing

    public static boolean checkHash(String passwordO,String passwordHash) {

         return BCrypt.checkpw(passwordO,passwordHash);

    }



}


