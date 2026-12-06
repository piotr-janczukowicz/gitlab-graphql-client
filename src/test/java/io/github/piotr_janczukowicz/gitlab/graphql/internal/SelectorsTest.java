package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAbuseReportUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementAlertSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignManagementUploadInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignManagementUploadInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignManagementUploadPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSetDueDateInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSetDueDatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMutationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectIssuesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectIssuesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQuerySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSearchBlobLineSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetCustomFieldFilterInputType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.Upload;
import io.github.piotr_janczukowicz.graphql.internal.Planned;
import io.github.piotr_janczukowicz.graphql.internal.QueryDocument;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.graphql.AbstractSelectorsTest;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import org.assertj.core.api.ThrowableAssert.ThrowingCallable;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

@UnitTest
class SelectorsTest extends AbstractSelectorsTest<GitLabQuerySelector, GitLabMutationSelector> {

    private static final JsonMapper MAPPER = JsonMapper.builder().build();
    private static final String FULL_PATH = "group/project";

    @Override
    protected Plan planQuery(final Function<GitLabQuerySelector, ?> selection) {
        return plan(Selectors.PLANNER.planQuery(selection));
    }

    @Override
    protected Plan planMutation(final Function<GitLabMutationSelector, ?> selection) {
        return plan(Selectors.PLANNER.planMutation(selection));
    }

    private static Plan plan(final Planned<?> planned) {
        return new Plan(planned.document().text(), planned.document().variables(), planned::map);
    }

    @Override
    protected Function<GitLabQuerySelector, ?> rootQuery() {
        return query -> query.project(FULL_PATH, project -> List.of(project.id(), project.name(), project.createdAt()));
    }

    @Override
    protected String rootQueryText() {
        return "query($fullPath:ID!){project(fullPath:$fullPath){id name createdAt}}";
    }

    @Override
    protected Map<String, Object> rootQueryVariables() {
        return Map.of("fullPath", FULL_PATH);
    }

    @Override
    protected Function<GitLabQuerySelector, ?> queryWithNullRequiredArgument() {
        return selector -> selector.project(null, GitLabProjectSelector::name);
    }

    @Override
    protected String nullRequiredArgumentName() {
        return "fullPath";
    }

    @Override
    protected Function<GitLabQuerySelector, Connection<String>> pagedQuery(final @Nullable Paging paging) {
        return query -> query.project(FULL_PATH, project -> project.issues(paging, GitLabIssueSelector::title));
    }

    @Override
    protected String pagedField() {
        return "issues";
    }

    @Override
    protected String pagedQueryText() {
        return "query($fullPath:ID!,$first:Int!){project(fullPath:$fullPath)"
                + "{issues(first:$first){nodes{title} pageInfo{hasNextPage endCursor}}}}";
    }

    private static Function<GitLabQuerySelector, Connection<String>> pageWith(final GitLabProjectIssuesFilter filter) {
        return query -> query.project(
                FULL_PATH, project -> project.issues(Paging.first(10), filter, GitLabIssueSelector::title));
    }

    @Override
    protected Function<GitLabQuerySelector, ?> enumFilterQuery() {
        return query -> query.project(
                FULL_PATH,
                project -> project.issues(
                        Paging.first(10),
                        GitLabProjectIssuesFilterBuilder.builder()
                                .state(GitLabIssuableState.OPENED)
                                .sort(GitLabIssueSort.UPDATED_DESC)
                                .build(),
                        GitLabIssueSelector::title));
    }

    @Override
    protected List<String> enumFilterTextFragments() {
        return List.of("$state:IssuableState", "$sort:IssueSort");
    }

    @Override
    protected Map<String, Object> enumFilterVariables() {
        return Map.of("state", "opened", "sort", "UPDATED_DESC", "first", 10);
    }

    @Override
    protected ThrowingCallable buildFilterWithNullListElement() {
        final GitLabProjectIssuesFilterBuilder builder =
                GitLabProjectIssuesFilterBuilder.builder().labelName(Arrays.asList("bug", null));
        return builder::build;
    }

    @Override
    protected Function<GitLabQuerySelector, ?> queryWithUnrecognizedEnum() {
        return pageWith(GitLabProjectIssuesFilterBuilder.builder()
                .types(List.of(GitLabIssueType.ISSUE, GitLabIssueType.UNRECOGNIZED))
                .build());
    }

    @Override
    protected Function<GitLabQuerySelector, ?> objectFilterQuery() {
        return pageWith(GitLabProjectIssuesFilterBuilder.builder()
                .customField(List.of(new GitLabWorkItemWidgetCustomFieldFilterInputType("1", null, List.of("a"), null)))
                .sort(GitLabIssueSort.UPDATED_DESC)
                .build());
    }

    @Override
    protected List<String> objectFilterTextFragments() {
        return List.of("$customField:[WorkItemWidgetCustomFieldFilterInputType!]", "$sort:IssueSort");
    }

    @Override
    protected Map<String, Object> objectFilterVariables() {
        return Map.of(
                "customField",
                List.of(Map.of("customFieldId", "1", "selectedOptionIds", List.of("a"))),
                "sort",
                "UPDATED_DESC");
    }

    @Override
    protected Function<GitLabQuerySelector, Connection<String>> unrecognizedStateQuery() {
        return selector -> selector.project(
                FULL_PATH,
                project -> project.issues(Paging.first(10), issue -> switch (issue.state()) {
                    case OPENED, CLOSED, LOCKED, ALL -> issue.title();
                    case UNRECOGNIZED -> throw new IllegalStateException("unknown state");
                }));
    }

    @Override
    protected String unrecognizedStateResponse() {
        return """
                {"project":{"issues":{"nodes":[{"state":"opened","title":"t"}],
                 "pageInfo":{"hasNextPage":false,"endCursor":null}}}}
                """;
    }

    @Override
    protected Function<GitLabQuerySelector, ?> queryWithNullFilter() {
        return pageWith(null);
    }

    private static Function<GitLabMutationSelector, List<String>> dueDateMutation(
            final GitLabIssueSetDueDateInput input) {
        return selector -> selector.issueSetDueDate(input, GitLabIssueSetDueDatePayloadSelector::errors);
    }

    @Override
    protected Function<GitLabMutationSelector, ?> inputMutation() {
        return dueDateMutation(new GitLabIssueSetDueDateInput(null, FULL_PATH, "1", null));
    }

    @Override
    protected String inputMutationText() {
        return "mutation($input:IssueSetDueDateInput!){issueSetDueDate(input:$input){errors}}";
    }

    @Override
    protected Map<String, Object> inputMutationInput() {
        return Map.of("projectPath", FULL_PATH, "iid", "1");
    }

    @Override
    protected Function<GitLabQuerySelector, ?> branchQuery() {
        return selector -> selector.currentUser(user -> user.todos(
                Paging.first(1),
                todo -> todo.target(target -> {
                    target.on(GitLabIssueSelector.class, GitLabIssueSelector::title);
                    return target.on(
                            GitLabMergeRequestSelector.class,
                            mergeRequest -> mergeRequest.title() + mergeRequest.iid());
                })));
    }

    @Override
    protected String branchFragmentText() {
        return "target{__typename ... on Issue{title} ... on MergeRequest{title iid}}";
    }

    @Override
    protected Function<GitLabQuerySelector, ?> impossibleTypeQuery() {
        return selector -> selector.currentUser(user -> user.todos(
                Paging.first(1),
                todo -> todo.target(target -> target.on(
                        GitLabAbuseReportUploadRegistrySelector.class, GitLabAbuseReportUploadRegistrySelector::id))));
    }

    @Override
    protected String impossibleTypeMessage() {
        return "GitLabAbuseReportUploadRegistrySelector is not a possible type of GitLabTodoableSelector";
    }

    @Override
    protected Function<GitLabQuerySelector, ?> valueUnionQuery() {
        return query -> query.project(
                FULL_PATH,
                project -> project.alertManagementAlerts(Paging.first(1), GitLabAlertManagementAlertSelector::details)
                        .items()
                        .getFirst());
    }

    @Override
    protected String valueUnionResponse(final String value) {
        return "{\"project\":{\"alertManagementAlerts\":{\"nodes\":[{\"details\":" + value + "}],"
                + "\"pageInfo\":{\"hasNextPage\":false,\"endCursor\":null}}}}";
    }

    @Override
    protected Object valueUnionOf(final String text) {
        return GitLabJson.of(text);
    }

    @Override
    protected Object valueUnionOf(final List<String> texts) {
        return GitLabJson.of(List.<Object>copyOf(texts));
    }

    @Override
    protected Function<GitLabQuerySelector, List<OffsetDateTime>> offsetQuery() {
        return query -> query.project(
                FULL_PATH,
                project -> project.mergeRequest(
                        "1",
                        mergeRequest -> mergeRequest
                                .commits(
                                        Paging.first(1),
                                        commit -> List.of(commit.authoredDate(), commit.committedDate()))
                                .items()
                                .getFirst()));
    }

    @Override
    protected String offsetResponse(final String first, final String second) {
        return "{\"project\":{\"mergeRequest\":{\"commits\":{\"nodes\":[{\"authoredDate\":\"" + first
                + "\",\"committedDate\":\"" + second + "\"}],"
                + "\"pageInfo\":{\"hasNextPage\":false,\"endCursor\":null}}}}}";
    }

    @Override
    protected Function<GitLabQuerySelector, Instant> instantQuery() {
        return query -> query.project(FULL_PATH, GitLabProjectSelector::createdAt);
    }

    @Override
    protected String instantResponse(final String timestamp) {
        return "{\"project\":{\"createdAt\":\"" + timestamp + "\"}}";
    }

    @Override
    protected Function<GitLabMutationSelector, ?> clearMutation() {
        return dueDateMutation(new GitLabIssueSetDueDateInput(null, FULL_PATH, "1", OptionalNull.ofNull()));
    }

    @Override
    protected Map<String, @Nullable Object> clearMutationInput() {
        final Map<String, @Nullable Object> input = new HashMap<>();
        input.put("projectPath", FULL_PATH);
        input.put("iid", "1");
        input.put("dueDate", null);
        return input;
    }

    private static Function<GitLabQuerySelector, List<List<List<List<List<Integer>>>>>> highlights() {
        return query -> query.blobSearch(
                "needle",
                search -> search.files(
                        file -> file.chunks(chunk -> chunk.lines(GitLabSearchBlobLineSelector::highlights))));
    }

    @Test
    void map_shouldReadAListOfLists_whenAnExperimentalSearchReturnsHighlights() {
        final Planned<List<List<List<List<List<Integer>>>>>> planned = Selectors.PLANNER.planQuery(highlights());
        final JsonNode data = MAPPER.readTree("""
                {"blobSearch":{"files":[{"chunks":[{"lines":[{"highlights":[[1,4],[7,9]]}]}]}]}}
                """);

        final List<List<List<List<List<Integer>>>>> values = planned.map(data);

        assertThat(values).isEqualTo(List.of(List.of(List.of(List.of(List.of(1, 4), List.of(7, 9))))));
    }

    @Test
    void planMutation_shouldPutTheUploadInTheVariables_whenTheInputCarriesAFile() {
        final Upload file = Upload.of("design.png", "image/png", new byte[] {1, 2});
        final GitLabDesignManagementUploadInput input = GitLabDesignManagementUploadInputBuilder.builder()
                .projectPath(FULL_PATH)
                .iid("1")
                .files(List.of(file))
                .build();
        final Function<GitLabMutationSelector, List<String>> mutation =
                selector -> selector.designManagementUpload(input, GitLabDesignManagementUploadPayloadSelector::errors);

        final QueryDocument document = Selectors.PLANNER.planMutation(mutation).document();

        assertSoftly(softly -> {
            softly.assertThat(document.text())
                    .isEqualTo("mutation($input:DesignManagementUploadInput!)"
                            + "{designManagementUpload(input:$input){errors}}");
            softly.assertThat(document.variables().get("input"))
                    .isEqualTo(Map.of("projectPath", FULL_PATH, "iid", "1", "files", List.of(file)));
        });
    }
}
