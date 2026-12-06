package io.github.piotr_janczukowicz.gitlab.graphql;

import io.github.piotr_janczukowicz.graphql.GraphQLError;
import io.github.piotr_janczukowicz.graphql.GraphQLException;
import java.io.Serial;
import java.util.List;

/**
 * GitLab answered a GraphQL request with a non-empty {@code errors} list. The request fails as a whole, even when
 * GitLab also returned partial data. A mutation that GitLab refused in its payload's own {@code errors} field is no
 * such error: that field is read like any other.
 */
public final class GitLabGraphQLException extends GraphQLException {

    @Serial
    private static final long serialVersionUID = 1L;

    GitLabGraphQLException(final List<GraphQLError> errors) {
        super(errors);
    }
}
