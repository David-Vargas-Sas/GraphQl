package com.api.gateway.client;

import com.api.gateway.dto.CompanyDto;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class CompanyGatewayClient {

    private final GraphqlHttpClient graphqlHttpClient;
    private final String sgdeaGraphqlUrl;

    public CompanyGatewayClient(
            GraphqlHttpClient graphqlHttpClient,
            @Value("${services.sgdea.graphql-url}") String sgdeaGraphqlUrl
    ) {
        this.graphqlHttpClient = graphqlHttpClient;
        this.sgdeaGraphqlUrl = sgdeaGraphqlUrl;
    }

    public List<CompanyDto> findAll() {
        String query = """
                query {
                  companies {
                    id
                    name
                    nit
                    address
                    phone
                    email
                    active
                  }
                }
                """;

        JsonNode data = graphqlHttpClient.execute(sgdeaGraphqlUrl, query);
        List<CompanyDto> companies = new ArrayList<>();
        data.path("companies").forEach(node -> companies.add(graphqlHttpClient.convert(node, CompanyDto.class)));
        return companies;
    }

    public CompanyDto findById(Long id) {
        String query = """
                query {
                  companyById(id: %d) {
                    id
                    name
                    nit
                    address
                    phone
                    email
                    active
                  }
                }
                """.formatted(id);

        JsonNode data = graphqlHttpClient.execute(sgdeaGraphqlUrl, query);
        return graphqlHttpClient.convert(data.path("companyById"), CompanyDto.class);
    }
}
