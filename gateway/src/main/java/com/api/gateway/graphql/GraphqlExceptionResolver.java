package com.api.gateway.graphql;

import com.api.gateway.exception.GatewayException;
import graphql.GraphQLError;
import graphql.GraphqlErrorBuilder;
import graphql.schema.DataFetchingEnvironment;
import java.util.Map;
import org.springframework.graphql.execution.DataFetcherExceptionResolverAdapter;
import org.springframework.stereotype.Component;

@Component
public class GraphqlExceptionResolver extends DataFetcherExceptionResolverAdapter {

    @Override
    protected GraphQLError resolveToSingleError(Throwable exception, DataFetchingEnvironment environment) {
        if (exception instanceof GatewayException) {
            return GraphqlErrorBuilder.newError(environment)
                    .message(exception.getMessage())
                    .extensions(Map.of(
                            "status", 502,
                            "code", "GATEWAY_ERROR"
                    ))
                    .build();
        }

        return null;
    }
}
