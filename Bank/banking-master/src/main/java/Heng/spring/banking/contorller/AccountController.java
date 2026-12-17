package Heng.spring.banking.contorller;

import org.springframework.web.bind.annotation.*;
import Heng.spring.banking.dto.AccountRequest;
import Heng.spring.banking.dto.AccountResponse;
import Heng.spring.banking.service.AccountService;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public AccountResponse crateAccount(@RequestBody AccountRequest accountRequest) {
        return accountService.saveAccount(accountRequest);
    }

    @GetMapping
    public List<AccountResponse> getAll() {
        return accountService.getAll();
    }

    @GetMapping("/{id}")
    public AccountResponse findById(@PathVariable Integer id) {
        return accountService.getAccountById(id);
    }

    @PutMapping("/{id}")
    public AccountResponse updatedAccount(@PathVariable Integer id, @RequestBody AccountRequest account){
       return accountService.updatedAccount(id, account);
    }

    @DeleteMapping("/{id}")
    public String deletedAccount(@PathVariable Integer id){
        accountService.deletedAccount(id);
        return "Deleted success";
    }




}
