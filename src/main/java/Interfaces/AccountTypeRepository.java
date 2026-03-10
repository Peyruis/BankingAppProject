package Interfaces;

import ENUMS.AccType;
import Model.AccountType;

import java.util.Optional;

public interface AccountTypeRepository extends Repository<AccountType> {
    Optional<AccountType> findByName(AccType acc);
}
