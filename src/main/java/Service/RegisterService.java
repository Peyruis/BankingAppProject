package Service;

import DB_CONFIG.DataBaseConfig;
import Interfaces.UserRepository;
import Model.Account;
import Model.User;
import PasswordUtil.PasswordHash;
import Repository.UserRepositoryImpl;

import java.util.Optional;


public class RegisterService {

    private final UserRepository repo;

    public RegisterService(UserRepository repo) {
        this.repo = repo;
    }





    public Optional<User> register(User user) {

        var hashP = PasswordHash.passHash(user.getPasswordHash());

        user.setPasswordHash(hashP);

        if(repo.exists(user.getUsername())) {
            return Optional.empty();
        }

        repo.save(user);
        return Optional.of(user);

    }





}
