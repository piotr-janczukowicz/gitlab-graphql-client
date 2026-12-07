package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUpdateIssueInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabUpdateIssueInputBuilder builder = GitLabUpdateIssueInputBuilder.builder(
                        ModelCatalogFixtures.updateIssueInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenIidIsNull() {
        final GitLabUpdateIssueInputBuilder builder = GitLabUpdateIssueInputBuilder.builder(
                        ModelCatalogFixtures.updateIssueInput())
                .iid(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("iid");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdateIssueInput input = GitLabUpdateIssueInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("iid", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdateIssueInput input = GitLabUpdateIssueInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .iid("x")
                .description("x")
                .dueDate(LocalDate.of(2024, 5, 1))
                .confidential(true)
                .locked(true)
                .type(GitLabIssueType.ISSUE)
                .lockVersion(1)
                .title("x")
                .milestoneId(OptionalNull.of("x"))
                .addLabelIds(List.of("x"))
                .removeLabelIds(List.of("x"))
                .labelIds(List.of("x"))
                .stateEvent(GitLabIssueStateEvent.REOPEN)
                .timeEstimate(OptionalNull.of("x"))
                .healthStatus(GitLabHealthStatus.ON_TRACK)
                .weight(1)
                .epicId(OptionalNull.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("iid", "x"),
                        entry("description", "x"),
                        entry("dueDate", "2024-05-01"),
                        entry("confidential", true),
                        entry("locked", true),
                        entry("type", "ISSUE"),
                        entry("lockVersion", 1),
                        entry("title", "x"),
                        entry("milestoneId", "x"),
                        entry("addLabelIds", List.of("x")),
                        entry("removeLabelIds", List.of("x")),
                        entry("labelIds", List.of("x")),
                        entry("stateEvent", "REOPEN"),
                        entry("timeEstimate", "x"),
                        entry("healthStatus", "onTrack"),
                        entry("weight", 1),
                        entry("epicId", "x"));
    }

    @Test
    void toVariable_shouldSendNull_whenMilestoneIdIsExplicitlyNull() {
        final GitLabUpdateIssueInput input = GitLabUpdateIssueInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .milestoneId(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("milestoneId", null);
    }

    @Test
    void toVariable_shouldSendNull_whenTimeEstimateIsExplicitlyNull() {
        final GitLabUpdateIssueInput input = GitLabUpdateIssueInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .timeEstimate(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("timeEstimate", null);
    }

    @Test
    void toVariable_shouldSendNull_whenEpicIdIsExplicitlyNull() {
        final GitLabUpdateIssueInput input = GitLabUpdateIssueInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .epicId(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("epicId", null);
    }
}
