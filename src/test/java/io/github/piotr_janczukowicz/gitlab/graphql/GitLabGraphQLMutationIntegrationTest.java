package io.github.piotr_janczukowicz.gitlab.graphql;

import static com.github.tomakehurst.wiremock.client.WireMock.aMultipart;
import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.binaryEqualTo;
import static com.github.tomakehurst.wiremock.client.WireMock.containing;
import static com.github.tomakehurst.wiremock.client.WireMock.equalToJson;
import static com.github.tomakehurst.wiremock.client.WireMock.post;
import static com.github.tomakehurst.wiremock.client.WireMock.postRequestedFor;
import static com.github.tomakehurst.wiremock.client.WireMock.urlEqualTo;
import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.wireMockConfig;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpStatus.OK;
import static io.github.piotr_janczukowicz.test.http.StubHttpServer.status;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import com.github.tomakehurst.wiremock.http.Fault;
import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClientConfiguration;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClients;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsValue;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCreateCustomDashboardInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCreateCustomDashboardInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCreateIssueInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCreateIssueInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomDashboardSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignManagementUploadInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignManagementUploadInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignManagementUploadPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSetWeightInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSetWeightPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJobPlayInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJobPlayInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJobPlayPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.Upload;
import io.github.piotr_janczukowicz.http.client.authentication.AuthenticationProviders;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabGraphQLMutationIntegrationTest {

    private static final String PATH = "/api/graphql";
    private static final byte[] CONTENT = "design".getBytes(StandardCharsets.UTF_8);

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    @RegisterExtension
    static final WireMockExtension MULTIPART = WireMockExtension.newInstance()
            .options(wireMockConfig().dynamicPort())
            .build();

    private static GitLabClient client(final URI baseUri) {
        final GitLabClientConfiguration configuration = GitLabClientConfiguration.builder()
                .settings(s -> s.baseUri(baseUri))
                .build();
        return GitLabClients.create(AuthenticationProviders.bearer("gl-token"), "test-agent/1.0", configuration);
    }

    private static StubHttpServer.StubResponse jsonOk(final String json) {
        return status(OK).header("Content-Type", "application/json").body(json.getBytes(StandardCharsets.UTF_8));
    }

    private static GitLabCreateIssueInput input() {
        return GitLabCreateIssueInputBuilder.builder()
                .projectPath("group/project")
                .title("Bug")
                .build();
    }

    private static GitLabCiInputsInput value(final GitLabCiInputsValue value) {
        return GitLabCiInputsInputBuilder.builder().name("n").value(value).build();
    }

    @Test
    void mutate_shouldReturnThePayloadErrors_whenGitLabRefusedTheMutationInItsPayload() throws Exception {
        HTTP.stub(POST, PATH, jsonOk("""
                {"data":{"createIssue":{"errors":["Title can't be blank"],"issue":null}}}
                """));
        final GitLabCreateIssueInput input = input();

        final List<String> errors;
        try (GitLabClient client = client(HTTP.baseUri())) {
            final GitLabGraphQL graphql = GitLabGraphQL.of(client);

            errors = graphql.mutate(mutation -> mutation.createIssue(input, payload -> payload.errors()));
        }

        assertThat(errors).containsExactly("Title can't be blank");
    }

    @Test
    void mutate_shouldSendAnExplicitNull_whenTheFieldIsCleared() throws Exception {
        HTTP.stub(POST, PATH, jsonOk("{\"data\":{\"issueSetWeight\":{\"errors\":[]}}}"));

        try (GitLabClient client = client(HTTP.baseUri())) {
            final GitLabGraphQL graphql = GitLabGraphQL.of(client);

            graphql.mutate(mutation -> mutation.issueSetWeight(
                    GitLabIssueSetWeightInputBuilder.builder()
                            .projectPath("group/project")
                            .iid("1")
                            .weight(OptionalNull.ofNull())
                            .build(),
                    GitLabIssueSetWeightPayloadSelector::errors));
        }

        HTTP.verifyBody(
                POST,
                PATH,
                "{\"query\":\"mutation($input:IssueSetWeightInput!){issueSetWeight(input:$input){errors}}\","
                        + "\"variables\":{\"input\":{\"projectPath\":\"group/project\",\"iid\":\"1\",\"weight\":null}}}");
    }

    @Test
    void mutate_shouldSendTheJsonOfEveryKind_whenAnInputHoldsValues() throws Exception {
        HTTP.stub(POST, PATH, jsonOk("{\"data\":{\"jobPlay\":{\"errors\":[]}}}"));
        final GitLabJobPlayInput input = GitLabJobPlayInputBuilder.builder()
                .id("gid://gitlab/Ci::Processable/1")
                .inputs(List.of(
                        value(GitLabCiInputsValue.of("a")),
                        value(GitLabCiInputsValue.of(List.<Object>of("b", 1))),
                        value(GitLabCiInputsValue.of(new BigDecimal("1.5"))),
                        value(GitLabCiInputsValue.of(true))))
                .build();

        try (GitLabClient client = client(HTTP.baseUri())) {
            final GitLabGraphQL graphql = GitLabGraphQL.of(client);

            graphql.mutate(mutation -> mutation.jobPlay(input, GitLabJobPlayPayloadSelector::errors));
        }

        HTTP.verifyBody(
                POST,
                PATH,
                "{\"query\":\"mutation($input:JobPlayInput!){jobPlay(input:$input){errors}}\",\"variables\":{\"input\":"
                        + "{\"id\":\"gid://gitlab/Ci::Processable/1\",\"inputs\":["
                        + "{\"name\":\"n\",\"value\":\"a\"},"
                        + "{\"name\":\"n\",\"value\":[\"b\",1]},"
                        + "{\"name\":\"n\",\"value\":1.5},"
                        + "{\"name\":\"n\",\"value\":true}]}}}");
    }

    @Test
    void mutate_shouldSendTheMapAndReadTheJson_whenTheInputAndThePayloadHoldJson() throws Exception {
        HTTP.stub(POST, PATH, jsonOk("""
                {"data":{"createCustomDashboard":{"dashboard":{"config":{"panels":[{"id":"a"}]}}}}}
                """));
        final GitLabCreateCustomDashboardInput input = GitLabCreateCustomDashboardInputBuilder.builder()
                .config(GitLabJson.of(Map.of("panels", List.of(Map.of("id", "a")))))
                .build();

        final GitLabJson config;
        try (GitLabClient client = client(HTTP.baseUri())) {
            final GitLabGraphQL graphql = GitLabGraphQL.of(client);

            config = graphql.mutate(mutation -> mutation.createCustomDashboard(
                    input, payload -> payload.dashboard(GitLabCustomDashboardSelector::config)));
        }

        assertSoftly(softly -> {
            softly.assertThat(config).isEqualTo(GitLabJson.of(Map.of("panels", List.of(Map.of("id", "a")))));
            HTTP.verifyBody(
                    POST,
                    PATH,
                    "{\"query\":\"mutation($input:CreateCustomDashboardInput!)"
                            + "{createCustomDashboard(input:$input){dashboard{config}}}\","
                            + "\"variables\":{\"input\":{\"config\":{\"panels\":[{\"id\":\"a\"}]}}}}");
        });
    }

    @Test
    void mutate_shouldSendAMultipartRequest_whenTheInputCarriesAnUpload() throws Exception {
        MULTIPART.stubFor(post(urlEqualTo(PATH))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"data\":{\"designManagementUpload\":{\"errors\":[]}}}")));
        final GitLabDesignManagementUploadInput input = GitLabDesignManagementUploadInputBuilder.builder()
                .projectPath("group/project")
                .iid("1")
                .files(List.of(Upload.of("design.png", "image/png", CONTENT)))
                .build();

        final List<String> errors;
        try (GitLabClient client = client(URI.create(MULTIPART.baseUrl()))) {
            final GitLabGraphQL graphql = GitLabGraphQL.of(client);

            errors = graphql.mutate(mutation ->
                    mutation.designManagementUpload(input, GitLabDesignManagementUploadPayloadSelector::errors));
        }

        assertSoftly(softly -> {
            softly.assertThat(errors).isEmpty();
            MULTIPART.verify(postRequestedFor(urlEqualTo(PATH))
                    .withHeader("Content-Type", containing("multipart/form-data"))
                    .withHeader("Authorization", containing("Bearer gl-token"))
                    .withRequestBodyPart(aMultipart("operations")
                            .withBody(equalToJson("{\"query\":\"mutation($input:DesignManagementUploadInput!)"
                                    + "{designManagementUpload(input:$input){errors}}\","
                                    + "\"variables\":{\"input\":{\"projectPath\":\"group/project\",\"iid\":\"1\","
                                    + "\"files\":[null]}}}"))
                            .build())
                    .withRequestBodyPart(aMultipart("map")
                            .withBody(equalToJson("{\"0\":[\"variables.input.files.0\"]}"))
                            .build())
                    .withRequestBodyPart(
                            aMultipart("0").withBody(binaryEqualTo(CONTENT)).build()));
        });
    }

    @Test
    void mutate_shouldNotSendTheUploadAgain_whenTheConnectionIsResetAfterTheUpload() throws Exception {
        MULTIPART.stubFor(post(urlEqualTo(PATH)).willReturn(aResponse().withFault(Fault.CONNECTION_RESET_BY_PEER)));
        final GitLabDesignManagementUploadInput input = GitLabDesignManagementUploadInputBuilder.builder()
                .projectPath("group/project")
                .iid("1")
                .files(List.of(Upload.of("design.png", "image/png", CONTENT)))
                .build();

        final Throwable thrown;
        try (GitLabClient client = client(URI.create(MULTIPART.baseUrl()))) {
            final GitLabGraphQL graphql = GitLabGraphQL.of(client);

            thrown = catchThrowable(() -> graphql.mutate(mutation ->
                    mutation.designManagementUpload(input, GitLabDesignManagementUploadPayloadSelector::errors)));
        }

        assertSoftly(softly -> {
            softly.assertThat(thrown).isInstanceOf(IOException.class);
            MULTIPART.verify(1, postRequestedFor(urlEqualTo(PATH)));
        });
    }
}
