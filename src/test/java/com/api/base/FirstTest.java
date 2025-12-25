package com.api.base;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FirstTest {
    @Test
    void login(){
        AuthenticationService authService= new AuthenticationService();
       Response res=authService.login("{\"username\": \"fullaccess@yopmail.com\", \"password\": \"hPWo4JGcM10R+TrkepEBmQy65N8wq58vQd04PoNo8goIqPlpSPTUvdLggpasNmrvKtBkYAqL1bAukCUKmBddTzszvgyML2cYgc7COO9fCgs/LQMOFR/uTbme+MmqjTx6plGlRCU90JZELcOVw5af0VpzVF0ZIDtKoVckcql3eUaEtC41gDHJRQ17VqtxKMeVHRywcSO16ey00AK9V5PVY1QqOoNW1dFsphHk6mLiFlJVL07Ua8jFYuMba5ivDJdMk8e9K/O6AVlmyAi1PGguVyt/WEiurccOUze+kGYXT0t65l8ZKGXavvypdpAuhdlMQEXebbX9s24NlDEV64ykfA==\"}");
        System.out.println(res.statusCode());

        Assert.assertEquals(res.getStatusCode(), 200, "Login failed - Status code not matching");
    }


}
