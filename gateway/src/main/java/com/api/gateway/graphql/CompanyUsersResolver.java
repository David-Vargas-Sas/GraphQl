package com.api.gateway.graphql;

import com.api.gateway.client.UserGatewayClient;
import com.api.gateway.dto.CompanyDto;
import com.api.gateway.dto.UserDto;
import java.util.List;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

@Controller
public class CompanyUsersResolver {

    private final UserGatewayClient userGatewayClient;

    public CompanyUsersResolver(UserGatewayClient userGatewayClient) {
        this.userGatewayClient = userGatewayClient;
    }

    @SchemaMapping(typeName = "Company", field = "users")
    public List<UserDto> users(CompanyDto company) {
        return userGatewayClient.findByCompanyId(company.id());
    }
}
