//TODO: Design a bank system supporting transfer/deposit/withdraw with balance validation - LeetCode 2408
// Time: O(1) per operation
// Space: O(n) - balance array of n accounts

/*
! Design a bank account system (LeetCode design problem). A bank has n accounts numbered 1..n with initial balances given in an array.
*/

/*
! Implement transfer(account1, account2, money), deposit(account, money) and withdraw(account, money). Every operation must validate the account number and — for withdrawals/transfers — the balance, returning false and doing nothing when invalid, true when it succeeded.
*/

/*
! All amounts are 64-bit.
*/

//! Plain balance array with O(1) operations — no data structure cleverness needed.
//! One isValid() guard (1 <= account <= n) protects every operation; withdrawals/transfers additionally check balance[account-1] >= money before mutating.
//! Transfer = withdraw-then-deposit semantics inside a single validation.

public class Bank {
    private long[] balance;
    private int n;

    public Bank(long[] balance) {
        this.balance = balance;
        this.n = balance.length;
    }

    public boolean transfer(int account1, int account2, long money) {
        if (!isValid(account1) || !isValid(account2) || balance[account1 - 1] < money) {
            return false;
        }
        balance[account1 - 1] -= money;
        balance[account2 - 1] += money;
        return true;
    }

    public boolean deposit(int account, long money) {
        if (!isValid(account)) {
            return false;
        }
        balance[account - 1] += money;
        return true;
    }

    public boolean withdraw(int account, long money) {
        if (!isValid(account) || balance[account - 1] < money) {
            return false;
        }
        balance[account - 1] -= money;
        return true;
    }

    private boolean isValid(int account) {
        return account >= 1 && account <= n;
    }
}
