package io.github.piotr_janczukowicz.gitlab.graphql;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.graphql.internal.Selectors;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMutationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQuerySelector;
import io.github.piotr_janczukowicz.graphql.AbstractGraphQLClient;
import io.github.piotr_janczukowicz.graphql.Upload;
import io.github.piotr_janczukowicz.pagination.PaginationConfiguration;
import java.util.function.BiFunction;

/**
 * Sends typed GraphQL queries and mutations to GitLab. {@link #query}, {@link #mutate} and
 * {@link #paginate(BiFunction)} are those of {@link AbstractGraphQLClient}, which describes how a selection runs, pages
 * and fails; this class creates the client and states what is GitLab's own. A response with errors fails with a
 * {@link GitLabGraphQLException}.
 *
 * <h2>Endpoint</h2>
 *
 * A {@code POST} to {@code <instance>/api/graphql} through the {@link GitLabClient} the client was created from, so
 * transport, authentication, retry and rate-limit handling are the client's own. A request whose variables carry an
 * {@link Upload} is sent as a GraphQL multipart request; every other request is sent as JSON.
 *
 * <p>Authenticate the client with a personal, project or group access token or an OAuth 2.0 token. GitLab does not
 * accept a CI/CD job token on this endpoint (<a href="https://docs.gitlab.com/ci/jobs/ci_job_token/">CI/CD job
 * token</a>), so {@link #of(GitLabClient)} refuses a client whose credentials are a job token.
 *
 * <h2>Schema</h2>
 *
 * The generated selectors follow gitlab.com's schema. A field that an instance lacks (a newer field on an older
 * self-managed release, an Enterprise Edition field on Community Edition, a field behind a feature flag that is off)
 * fails with a {@link GitLabGraphQLException} naming the field.
 *
 * <h2>Limits</h2>
 *
 * GitLab refuses a query text over 10,000 characters and scores the complexity of a query; both refusals surface as
 * {@link GitLabGraphQLException}. GitLab returns at most 100 items per page.
 *
 * <p>A query, and so every page, is sent again after a read failure or a retried server status (502, 503 and 504 by
 * default), under the client's retry settings for {@code GET} requests, and is not paced. A mutation is sent once,
 * apart from a failure to open the connection and a rate-limit answer, and follows the client's mutation interval,
 * which is zero by default.
 *
 * <p>GitLab answers a rate limit with a 429, which the client waits out within its rate-limit wait limits. Beyond them
 * the answer surfaces as {@link io.github.piotr_janczukowicz.gitlab.client.exception.GitLabRateLimitException}. Later
 * requests then fail the same way without being sent until the reset, and {@code GitLabClient.lastRateLimit()} gives
 * that reset. A query that succeeds but spends the last request of the quota is returned, and the next request fails
 * the same way without being sent. A stream from {@link #paginate(BiFunction)} that failed this way goes on with the
 * page it failed on when {@code hasNext()} is called again after the reset.
 *
 * <h2>Refused mutations</h2>
 *
 * GitLab reports a mutation that did nothing in the {@code errors} field of its payload, with no GraphQL error: select
 * {@code errors} and treat a non-empty list as a failure. Such a mutation does not fail with a
 * {@link GitLabGraphQLException}.
 *
 * <h2>Paged selection</h2>
 *
 * {@code (query, paging) -> query.projects(paging, project -> project.fullPath())}.
 */
public final class GitLabGraphQL extends AbstractGraphQLClient<GitLabQuerySelector, GitLabMutationSelector> {

    private GitLabGraphQL(final GitLabCaller caller, final PaginationConfiguration pagination) {
        super(caller, caller::graphql, Selectors.PLANNER, pagination, GitLabGraphQLException::new);
    }

    /**
     * Creates a GraphQL client over a GitLab client. Its {@link GitLabClient#pagination() pagination settings} (page
     * size and page limit) apply to {@link #paginate(BiFunction)}.
     *
     * @param client the client that sends the requests; it stays open, and whoever created it closes it
     * @return the GraphQL client
     * @throws NullPointerException if the client is null
     * @throws IllegalArgumentException if the client authenticates with a CI/CD job token
     */
    public static GitLabGraphQL of(final GitLabClient client) {
        requireNonNull(client, "client");
        return new GitLabGraphQL(supported(GitLabCaller.of(client)), client.pagination());
    }

    private static GitLabCaller supported(final GitLabCaller caller) {
        try {
            caller.graphql();
        } catch (IllegalStateException e) {
            throw new IllegalArgumentException(e.getMessage(), e);
        }
        return caller;
    }
}
