/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import entity.Accounts;
import java.util.List;
import repository.AccountRepository;

/**
 *
 * @author Trần Minh Tuấn
 */
public class AccountService {
    private AccountRepository repo = new AccountRepository();

    public void createAccount(Accounts a) {
        repo.insertRec(a);
    }

    public void updateAccount(Accounts a) {
        repo.updateRec(a);
    }

    public void deleteAccount(String id) {
        repo.deleteRec(id);
    }

    public Accounts getAccountById(String id) {
        return repo.getObjectById(id);
    }

    public List<Accounts> getAllAccounts() {
        return repo.listAll();
    }

    public Accounts login(String account, String pass) {
        try {
            return repo.login(account, pass);
        } catch (Exception e) {
            return null;
        }
    }
}
