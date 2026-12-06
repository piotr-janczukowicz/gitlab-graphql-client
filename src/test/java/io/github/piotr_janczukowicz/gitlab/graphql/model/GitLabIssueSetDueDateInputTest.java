package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabIssueSetDueDateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabIssueSetDueDateInputBuilder builder = GitLabIssueSetDueDateInputBuilder.builder(
                        ModelCatalogFixtures.issueSetDueDateInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenIidIsNull() {
        final GitLabIssueSetDueDateInputBuilder builder = GitLabIssueSetDueDateInputBuilder.builder(
                        ModelCatalogFixtures.issueSetDueDateInput())
                .iid(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("iid");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabIssueSetDueDateInput input = GitLabIssueSetDueDateInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("iid", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabIssueSetDueDateInput input = GitLabIssueSetDueDateInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .iid("x")
                .dueDate(OptionalNull.of(Instant.parse("2024-05-01T10:15:30Z")))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("iid", "x"),
                        entry("dueDate", "2024-05-01T10:15:30Z"));
    }

    @Test
    void toVariable_shouldSendNull_whenDueDateIsExplicitlyNull() {
        final GitLabIssueSetDueDateInput input = GitLabIssueSetDueDateInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .dueDate(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("dueDate", null);
    }
}
