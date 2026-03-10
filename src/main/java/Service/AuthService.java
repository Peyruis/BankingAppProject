package Service;

import Interfaces.AccountRepository;
import Interfaces.UserRepository;
import Model.User;
import PasswordUtil.PasswordHash;
import Repository.UserRepositoryImpl;

import java.util.Optional;

public class AuthService {


    private final UserRepository userRepository;
    private final AccountRepository accountRepository;

    public AuthService(UserRepository repo,AccountRepository accountRepository) {
        this.userRepository= repo;
        this.accountRepository = accountRepository;
    }



    public Optional<User> auth(String username, String password) {

        if(username.isEmpty() || username.isBlank()) return Optional.empty();
        if(password.isBlank() || password.isEmpty()) return Optional.empty();

        return userRepository.findByUsername(username).filter(user -> PasswordHash.checkHash(password,user.getPasswordHash()));

    }


}
