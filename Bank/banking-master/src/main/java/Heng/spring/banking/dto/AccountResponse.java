package Heng.spring.banking.dto;

import lombok.Builder;
import Heng.spring.banking.entity.Account;

import java.math.BigDecimal;

@Builder
public record AccountResponse(
        Integer id,
        String accountName,
        BigDecimal balance
) {

    public static AccountResponse fromEntity(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getAccountName(),
                account.getBalance()
        );
    }
}
