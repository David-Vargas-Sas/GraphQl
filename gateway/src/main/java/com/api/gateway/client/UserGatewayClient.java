package com.api.gateway.client;

import com.api.gateway.dto.UserDto;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class UserGatewayClient {

    private final GraphqlHttpClient graphqlHttpClient;
    private final String usersGraphqlUrl;

    public UserGatewayClient(
            GraphqlHttpClient graphqlHttpClient,
            @Value("${services.users.graphql-url}") String usersGraphqlUrl
    ) {
        this.graphqlHttpClient = graphqlHttpClient;
        this.usersGraphqlUrl = usersGraphqlUrl;
    }

    public List<UserDto> findAll() {
        String query = """
                query {
                  users {
                    id
                    firstName
                    lastName
                    email
                    username
                    phone
                    companyId
                    role
                    active
                  }
                }
                """;

        JsonNode data = graphqlHttpClient.execute(usersGraphqlUrl, query);
        List<UserDto> users = new ArrayList<>();
        data.path("users").forEach(node -> users.add(graphqlHttpClient.convert(node, UserDto.class)));
        return users;
    }

    public UserDto findById(Long id) {
        String query = """
                query {
                  userById(id: %d) {
                    id
                    firstName
                    lastName
                    email
                    username
                    phone
                    companyId
                    role
                    active
                  }
                }
                """.formatted(id);

        JsonNode data = graphqlHttpClient.execute(usersGraphqlUrl, query);
        return graphqlHttpClient.convert(data.path("userById"), UserDto.class);
    }

    public List<UserDto> findByCompanyId(Long companyId) {
        String query = """
                query {
                  usersByCompanyId(companyId: %d) {
                    id
                    firstName
                    lastName
                    email
                    username
                    phone
                    companyId
                    role
                    active
                  }
                }
                """.formatted(companyId);

        JsonNode data = graphqlHttpClient.execute(usersGraphqlUrl, query);
        List<UserDto> users = new ArrayList<>();
        data.path("usersByCompanyId").forEach(node -> users.add(graphqlHttpClient.convert(node, UserDto.class)));
        return users;
    }
}
