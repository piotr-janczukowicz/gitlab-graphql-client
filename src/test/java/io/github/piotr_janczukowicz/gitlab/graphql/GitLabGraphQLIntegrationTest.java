package io.github.piotr_janczukowicz.gitlab.graphql;

import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpStatus.OK;
import static io.github.piotr_janczukowicz.test.http.StubHttpServer.status;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.gitlab.client.GitLabAuthenticationProviders;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClientConfiguration;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClients;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabForbiddenException;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabRateLimitException;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabUnauthorizedException;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCreateIssueInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCreateIssueInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQuerySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVisibilityLevelsEnum;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.http.HttpHeaderNames;
import io.github.piotr_janczukowicz.http.HttpHeaders;
import io.github.piotr_janczukowicz.http.HttpStatus;
import io.github.piotr_janczukowicz.http.client.HttpException;
import io.github.piotr_janczukowicz.http.client.authentication.AuthenticationProviders;
import io.github.piotr_janczukowicz.http.transport.HttpTransportConfiguration;
import io.github.piotr_janczukowicz.pagination.PaginationConfiguration;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.client.WireOptions;
import io.github.piotr_janczukowicz.testsupport.graphql.AbstractGraphQLClientTest;
import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@IntegrationTest
class GitLabGraphQLIntegrationTest
        extends AbstractGraphQLClientTest<
                GitLabClient, GitLabGraphQL, GitLabGraphQLIntegrationTest.Info, GitLabGraphQLIntegrationTest.Created> {

    private static final String PATH = "/api/graphql";

    record Info(String id, String name, Instant createdAt) {}

    record Created(List<String> errors, String iid) {}

    @Override
    protected Class<? extends HttpException> statusException(final int status) {
        return switch (status) {
            case 401 -> GitLabUnauthorizedException.class;
            case 403 -> GitLabForbiddenException.class;
            case 404 -> GitLabNotFoundException.class;
            default -> GitLabApiException.class;
        };
    }

    @Override
    protected GitLabGraphQL of(final GitLabClient client) {
        return GitLabGraphQL.of(client);
    }

    @Override
    protected GitLabClient client(final URI server, final WireOptions options) {
        final GitLabClientConfiguration configuration = GitLabClientConfiguration.builder()
                .baseUri(server)
                .pagination(options.pagination())
                .transport(HttpTransportConfiguration.builder()
                        .connectTimeout(options.connectTimeout())
                        .responseTimeout(options.responseTimeout())
                        .maxResponseBytes(options.maxResponseBytes())
                        .maxConcurrentRequests(options.maxConcurrentRequests())
                        .maxSlotWait(options.maxSlotWait())
                        .build())
                .mutationInterval(options.mutationInterval())
                .retry(options.retry())
                .defaultHeaders(HttpHeaders.of(options.defaultHeaders()))
                .build();
        return GitLabClients.create(AuthenticationProviders.bearer(options.token()), "test-agent/1.0", configuration);
    }

    @Override
    protected StubHttpServer.StubResponse rateLimitedResponse() {
        return status(HttpStatus.TOO_MANY_REQUESTS).header(HttpHeaderNames.RETRY_AFTER, "0");
    }

    @Override
    protected void ofNullClient() {
        final GitLabClient client = null;
        GitLabGraphQL.of(client);
    }

    @Override
    protected String path() {
        return PATH;
    }

    @Override
    protected Info query(final GitLabGraphQL graphql) throws IOException {
        return graphql.query(query ->
                query.project("group/project", project -> new Info(project.id(), project.name(), project.createdAt())));
    }

    @Override
    protected String queryRequest() {
        return "{\"query\":\"query($fullPath:ID!){project(fullPath:$fullPath){id name createdAt}}\","
                + "\"variables\":{\"fullPath\":\"group/project\"}}";
    }

    @Override
    protected String queryData() {
        return "{\"project\":{\"id\":\"gid://gitlab/Project/1\",\"name\":\"Project\","
                + "\"createdAt\":\"2024-05-01T12:15:30+02:00\"}}";
    }

    @Override
    protected Info queryResult() {
        return new Info("gid://gitlab/Project/1", "Project", Instant.parse("2024-05-01T10:15:30Z"));
    }

    @Override
    protected @Nullable Info queryNullResult(final GitLabGraphQL graphql) throws IOException {
        return graphql.query(query -> query.issue(
                "gid://gitlab/Issue/1",
                issue -> issue.author(author -> {
                    final @Nullable String email = author.publicEmail();
                    return email == null ? null : new Info(email, "", Instant.EPOCH);
                })));
    }

    @Override
    protected String nullResultData() {
        return "{\"issue\":{\"author\":{\"publicEmail\":null}}}";
    }

    @Override
    protected String nullRootData() {
        return "{\"project\":null}";
    }

    @Override
    protected Connection<String> page(final GitLabGraphQL graphql, final Paging paging) throws IOException {
        return graphql.query(query -> paths(query, paging));
    }

    @Override
    protected Stream<String> paginate(final GitLabGraphQL graphql) {
        return graphql.paginate(GitLabGraphQLIntegrationTest::paths);
    }

    @Override
    protected Stream<String> paginate(final GitLabGraphQL graphql, final @Nullable Paging paging) {
        return graphql.paginate(paging, GitLabGraphQLIntegrationTest::paths);
    }

    @Override
    protected Stream<String> paginateFiltered(final GitLabGraphQL graphql, final Paging paging) {
        return graphql.paginate(paging, GitLabGraphQLIntegrationTest::privatePaths);
    }

    @Override
    protected String filteredFirstPageRequest(final int first) {
        return "{\"query\":\"query($first:Int!,$visibilityLevel:VisibilityLevelsEnum)"
                + "{projects(first:$first,visibilityLevel:$visibilityLevel)"
                + "{nodes{fullPath} pageInfo{hasNextPage endCursor}}}\","
                + "\"variables\":{\"first\":" + first + ",\"visibilityLevel\":\"private\"}}";
    }

    @Override
    protected String filteredNextPageRequest(final int first, final String after) {
        return "{\"query\":\"query($first:Int!,$after:String,$visibilityLevel:VisibilityLevelsEnum)"
                + "{projects(first:$first,after:$after,visibilityLevel:$visibilityLevel)"
                + "{nodes{fullPath} pageInfo{hasNextPage endCursor}}}\","
                + "\"variables\":{\"first\":" + first + ",\"after\":\"" + after
                + "\",\"visibilityLevel\":\"private\"}}";
    }

    @Override
    protected String firstPageRequest(final int first) {
        return "{\"query\":\"query($first:Int!){projects(first:$first)"
                + "{nodes{fullPath} pageInfo{hasNextPage endCursor}}}\",\"variables\":{\"first\":" + first + "}}";
    }

    @Override
    protected String nextPageRequest(final int first, final String after) {
        return "{\"query\":\"query($first:Int!,$after:String){projects(first:$first,after:$after)"
                + "{nodes{fullPath} pageInfo{hasNextPage endCursor}}}\",\"variables\":{\"first\":" + first
                + ",\"after\":\"" + after + "\"}}";
    }

    @Override
    protected String pageData(final String connection) {
        return "{\"projects\":" + connection + "}";
    }

    @Override
    protected String itemField() {
        return "fullPath";
    }

    @Override
    protected @Nullable Created mutate(final GitLabGraphQL graphql) throws IOException {
        final GitLabCreateIssueInput input = GitLabCreateIssueInputBuilder.builder()
                .projectPath("group/project")
                .title("Bug")
                .build();
        return graphql.mutate(mutation -> mutation.createIssue(
                input, payload -> new Created(payload.errors(), payload.issue(GitLabIssueSelector::iid))));
    }

    @Override
    protected String mutationRequest() {
        return "{\"query\":\"mutation($input:CreateIssueInput!){createIssue(input:$input){errors issue{iid}}}\","
                + "\"variables\":{\"input\":{\"projectPath\":\"group/project\",\"title\":\"Bug\"}}}";
    }

    @Override
    protected String mutationData() {
        return "{\"createIssue\":{\"errors\":[],\"issue\":{\"iid\":\"7\"}}}";
    }

    @Override
    protected String nullPayloadData() {
        return "{\"createIssue\":null}";
    }

    @Override
    protected Created mutationResult() {
        return new Created(List.of(), "7");
    }

    private static Connection<String> paths(final GitLabQuerySelector query, final Paging paging) {
        return query.projects(paging, GitLabProjectSelector::fullPath);
    }

    private static Connection<String> privatePaths(final GitLabQuerySelector query, final Paging paging) {
        return query.projects(
                paging,
                GitLabQueryProjectsFilterBuilder.builder()
                        .visibilityLevel(GitLabVisibilityLevelsEnum.PRIVATE)
                        .build(),
                GitLabProjectSelector::fullPath);
    }

    private GitLabClient client() {
        return client(HTTP.baseUri(), "gl-token", PaginationConfiguration.defaults());
    }

    private static StubHttpServer.StubResponse jsonOk(final String json) {
        return status(OK).header("Content-Type", "application/json").body(json.getBytes(StandardCharsets.UTF_8));
    }

    @Test
    void query_shouldThrowTheGitLabException_whenTheResponseHasErrors() throws Exception {
        HTTP.stub(POST, PATH, jsonOk("{\"errors\":[{\"message\":\"not found\"}]}"));

        final Throwable thrown;
        try (GitLabClient client = client()) {
            final GitLabGraphQL graphql = GitLabGraphQL.of(client);

            thrown = catchThrowable(() -> query(graphql));
        }

        assertThat(thrown).isInstanceOf(GitLabGraphQLException.class);
    }

    @Test
    void query_shouldSendAnEnumArgumentByItsWireValue_whenTheFilterHoldsAVisibility() throws Exception {
        HTTP.stub(POST, PATH, jsonOk("""
                {"data":{"projects":{"nodes":[{"fullPath":"group/private"}],
                 "pageInfo":{"hasNextPage":false,"endCursor":null}}}}
                """));

        final Connection<String> page;
        try (GitLabClient client = client()) {
            final GitLabGraphQL graphql = GitLabGraphQL.of(client);

            page = graphql.query(query -> query.projects(
                    Paging.first(5),
                    GitLabQueryProjectsFilterBuilder.builder()
                            .visibilityLevel(GitLabVisibilityLevelsEnum.PRIVATE)
                            .build(),
                    GitLabProjectSelector::fullPath));
        }

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly("group/private");
            HTTP.verifyBody(
                    POST,
                    PATH,
                    "{\"query\":\"query($first:Int!,$visibilityLevel:VisibilityLevelsEnum)"
                            + "{projects(first:$first,visibilityLevel:$visibilityLevel)"
                            + "{nodes{fullPath} pageInfo{hasNextPage endCursor}}}\","
                            + "\"variables\":{\"first\":5,\"visibilityLevel\":\"private\"}}");
        });
    }

    @Test
    void query_shouldRetry_whenTheEndpointAnswersWithTooManyRequestsAndTheQuotaHeaders() throws Exception {
        HTTP.stub(
                POST,
                PATH,
                quotaHeaders(status(HttpStatus.TOO_MANY_REQUESTS), 0, Instant.now()),
                jsonOk("{\"data\":" + queryData() + "}"));

        final Object result;
        try (GitLabClient client = client(HTTP.baseUri(), WireOptions.defaults())) {
            result = query(GitLabGraphQL.of(client));
        }

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(queryResult());
            HTTP.verifyRequested(POST, PATH, 2);
        });
    }

    @Test
    void query_shouldNotSendTheNextQuery_whenTheQuotaIsSpentUntilAfterTheLongestWait() throws Exception {
        HTTP.stub(
                POST,
                PATH,
                quotaHeaders(
                        jsonOk("{\"data\":" + queryData() + "}"),
                        0,
                        Instant.now().plus(Duration.ofHours(1))));

        final Object first;
        final Throwable second;
        try (GitLabClient client = client(HTTP.baseUri(), WireOptions.defaults())) {
            final GitLabGraphQL graphql = GitLabGraphQL.of(client);

            first = query(graphql);
            second = catchThrowable(() -> query(graphql));
        }

        assertSoftly(softly -> {
            softly.assertThat(first).isEqualTo(queryResult());
            softly.assertThat(second).isInstanceOf(GitLabRateLimitException.class);
            HTTP.verifyRequested(POST, PATH, 1);
        });
    }

    @Test
    void query_shouldThrowTheRateLimitException_whenTheResetIsBeyondTheMaxWait() throws Exception {
        HTTP.stub(
                POST,
                PATH,
                quotaHeaders(
                        status(HttpStatus.TOO_MANY_REQUESTS), 0, Instant.now().plus(Duration.ofHours(1))),
                jsonOk("{\"data\":" + queryData() + "}"));

        final Throwable first;
        final Throwable second;
        try (GitLabClient client = client(HTTP.baseUri(), WireOptions.defaults())) {
            final GitLabGraphQL graphql = GitLabGraphQL.of(client);

            first = catchThrowable(() -> query(graphql));
            second = catchThrowable(() -> query(graphql));
        }

        assertSoftly(softly -> {
            softly.assertThat(first).isInstanceOf(GitLabRateLimitException.class);
            softly.assertThat(second).isInstanceOf(GitLabRateLimitException.class);
            HTTP.verifyRequested(POST, PATH, 1);
        });
    }

    @Test
    void query_shouldPostUnderTheSubPathOfTheInstance_whenTheInstanceRunsUnderARelativeUrlRoot() throws Exception {
        HTTP.stub(POST, "/gitlab/api/graphql", jsonOk("{\"data\":" + queryData() + "}"));

        final Object result;
        try (GitLabClient client = client(HTTP.uri("/gitlab"), WireOptions.defaults())) {
            result = query(GitLabGraphQL.of(client));
        }

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(queryResult());
            HTTP.verifyBody(POST, "/gitlab/api/graphql", queryRequest());
            HTTP.verifyRequested(POST, PATH, 0);
        });
    }

    @Test
    void of_shouldRefuseAndSendNothing_whenTheClientUsesAJobToken() throws Exception {
        HTTP.stub(POST, PATH, jsonOk("{\"data\":" + queryData() + "}"));
        final GitLabClientConfiguration configuration =
                GitLabClientConfiguration.builder().baseUri(HTTP.baseUri()).build();

        final Throwable thrown;
        try (GitLabClient client = GitLabClients.create(
                GitLabAuthenticationProviders.jobToken("job-secret"), "test-agent/1.0", configuration)) {
            thrown = catchThrowable(() -> GitLabGraphQL.of(client));
        }

        assertSoftly(softly -> {
            softly.assertThat(thrown)
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasCauseInstanceOf(IllegalStateException.class)
                    .hasMessageContaining("job token")
                    .hasMessageContaining("GraphQL");
            HTTP.verifyRequested(POST, PATH, 0);
        });
    }

    private static StubHttpServer.StubResponse quotaHeaders(
            final StubHttpServer.StubResponse response, final int remaining, final Instant reset) {
        return response.header("RateLimit-Limit", "600")
                .header("RateLimit-Observed", String.valueOf(600 - remaining))
                .header("RateLimit-Remaining", String.valueOf(remaining))
                .header("RateLimit-Reset", String.valueOf(reset.getEpochSecond()))
                .header("RateLimit-Name", "throttle_authenticated_api");
    }
}
