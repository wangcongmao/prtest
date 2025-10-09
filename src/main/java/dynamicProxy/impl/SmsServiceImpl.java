package dynamicProxy.impl;

import dynamicProxy.SmsService;

public class SmsServiceImpl implements SmsService {
    @Override
    public String send(String message) {

        System.out.println(message);
        return null;
    }

    @Override
    public String run(String message) {

        System.out.println("running...");
        return null;
    }
}
