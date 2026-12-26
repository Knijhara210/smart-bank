package model;

import java.math.BigDecimal;

public class currentaccount extends account 
{

    public currentaccount(String accountNumber,
                          BigDecimal balance) 
    {

        super(accountNumber, balance);
    }

    @Override
    public String getAccountType() 
    {
        return "Current Account";
    }

    @Override
    public BigDecimal calculateInterest() 
    {

        // Our basic SmartBank simulation gives no interest
        return BigDecimal.ZERO;
    }
}
