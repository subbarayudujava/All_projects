package com.nt.BankTransactionDetails;

public class CheckPinNo {
    public boolean verify(int pinNo) {
        return switch (pinNo) {
            case 1111 :yield true;
            case 2222 :yield true;
            case 3333 :yield true;
            case 4444 :yield true;
            case 5555 :yield true;
            default :yield false;
        };
    }
}
