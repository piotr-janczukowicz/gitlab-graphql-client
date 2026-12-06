package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCreateIssueInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabCreateIssueInputBuilder builder = GitLabCreateIssueInputBuilder.builder(
                        ModelCatalogFixtures.createIssueInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitLabCreateIssueInputBuilder builder = GitLabCreateIssueInputBuilder.builder(
                        ModelCatalogFixtures.createIssueInput())
                .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCreateIssueInput input = GitLabCreateIssueInputBuilder.builder()
                .projectPath("x")
                .title("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("title", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCreateIssueInput input = GitLabCreateIssueInputBuilder.builder()
                .clientMutationId("x")
                .description("x")
                .dueDate(LocalDate.of(2024, 5, 1))
                .confidential(true)
                .locked(true)
                .type(GitLabIssueType.ISSUE)
                .projectPath("x")
                .iid(1)
                .title("x")
                .milestoneId("x")
                .labels(List.of("x"))
                .labelIds(List.of("x"))
                .createdAt(Instant.parse("2024-05-01T10:15:30Z"))
                .mergeRequestToResolveDiscussionsOf("x")
                .discussionToResolve("x")
                .assigneeIds(List.of("x"))
                .moveBeforeId("x")
                .moveAfterId("x")
                .healthStatus(GitLabHealthStatus.ON_TRACK)
                .weight(1)
                .epicId("x")
                .iterationId("x")
                .iterationWildcardId(GitLabIssueCreationIterationWildcardId.CURRENT)
                .iterationCadenceId("x")
                .statusId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("description", "x"),
                        entry("dueDate", "2024-05-01"),
                        entry("confidential", true),
                        entry("locked", true),
                        entry("type", "ISSUE"),
                        entry("projectPath", "x"),
                        entry("iid", 1),
                        entry("title", "x"),
                        entry("milestoneId", "x"),
                        entry("labels", List.of("x")),
                        entry("labelIds", List.of("x")),
                        entry("createdAt", "2024-05-01T10:15:30Z"),
                        entry("mergeRequestToResolveDiscussionsOf", "x"),
                        entry("discussionToResolve", "x"),
                        entry("assigneeIds", List.of("x")),
                        entry("moveBeforeId", "x"),
                        entry("moveAfterId", "x"),
                        entry("healthStatus", "onTrack"),
                        entry("weight", 1),
                        entry("epicId", "x"),
                        entry("iterationId", "x"),
                        entry("iterationWildcardId", "CURRENT"),
                        entry("iterationCadenceId", "x"),
                        entry("statusId", "x"));
    }
}
