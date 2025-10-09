package dynamicProxy;

import dynamicProxy.impl.SmsServiceImpl;

public class main {
    public static void main(String[] args) {
        SmsService smsService = (SmsService) JdkProxyFactory.getProxy(new SmsServiceImpl());
        smsService.run("java");
    }
}
