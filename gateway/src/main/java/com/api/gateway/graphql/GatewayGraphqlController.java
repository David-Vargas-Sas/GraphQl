package com.api.gateway.graphql;

import com.api.gateway.client.CompanyGatewayClient;
import com.api.gateway.client.UserGatewayClient;
import com.api.gateway.dto.CompanyDto;
import com.api.gateway.dto.UserDto;
import java.util.List;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class GatewayGraphqlController {

    private final CompanyGatewayClient companyGatewayClient;
    private final UserGatewayClient userGatewayClient;

    public GatewayGraphqlController(
            CompanyGatewayClient companyGatewayClient,
            UserGatewayClient userGatewayClient
    ) {
        this.companyGatewayClient = companyGatewayClient;
        this.userGatewayClient = userGatewayClient;
    }

    @QueryMapping
    public List<CompanyDto> companies() {
        return companyGatewayClient.findAll();
    }

    @QueryMapping
    public CompanyDto companyById(@Argument Long id) {
        return companyGatewayClient.findById(id);
    }

    @QueryMapping
    public List<UserDto> users() {
        return userGatewayClient.findAll();
    }

    @QueryMapping
    public UserDto userById(@Argument Long id) {
        return userGatewayClient.findById(id);
    }

    @QueryMapping
    public List<UserDto> usersByCompanyId(@Argument Long companyId) {
        return userGatewayClient.findByCompanyId(companyId);
    }
}
