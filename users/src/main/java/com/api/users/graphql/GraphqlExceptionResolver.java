package com.api.users.graphql;

import com.api.users.users.exception.BusinessException;
import com.api.users.users.exception.ResourceNotFoundException;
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
        if (exception instanceof BusinessException) {
            return buildError(exception, environment, 409, "BUSINESS_ERROR");
        }

        if (exception instanceof ResourceNotFoundException) {
            return buildError(exception, environment, 404, "NOT_FOUND");
        }

        return null;
    }

    private GraphQLError buildError(
            Throwable exception,
            DataFetchingEnvironment environment,
            int status,
            String code
    ) {
        return GraphqlErrorBuilder.newError(environment)
                .message(exception.getMessage())
                .extensions(Map.of(
                        "status", status,
                        "code", code
                ))
                .build();
    }
}
