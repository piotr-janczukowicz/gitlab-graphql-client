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
class GitLabMergeRequestUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabMergeRequestUpdateInputBuilder builder = GitLabMergeRequestUpdateInputBuilder.builder(
                        ModelCatalogFixtures.mergeRequestUpdateInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenIidIsNull() {
        final GitLabMergeRequestUpdateInputBuilder builder = GitLabMergeRequestUpdateInputBuilder.builder(
                        ModelCatalogFixtures.mergeRequestUpdateInput())
                .iid(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("iid");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabMergeRequestUpdateInput input = GitLabMergeRequestUpdateInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("iid", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabMergeRequestUpdateInput input = GitLabMergeRequestUpdateInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .iid("x")
                .lockVersion(1)
                .title("x")
                .targetBranch("x")
                .description("x")
                .state(GitLabMergeRequestNewState.OPEN)
                .timeEstimate(OptionalNull.of("x"))
                .mergeAfter(OptionalNull.of(Instant.parse("2024-05-01T10:15:30Z")))
                .mergeBefore(OptionalNull.of(Instant.parse("2024-05-01T10:15:30Z")))
                .removeSourceBranch(true)
                .overrideRequestedChanges(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("iid", "x"),
                        entry("lockVersion", 1),
                        entry("title", "x"),
                        entry("targetBranch", "x"),
                        entry("description", "x"),
                        entry("state", "OPEN"),
                        entry("timeEstimate", "x"),
                        entry("mergeAfter", "2024-05-01T10:15:30Z"),
                        entry("mergeBefore", "2024-05-01T10:15:30Z"),
                        entry("removeSourceBranch", true),
                        entry("overrideRequestedChanges", true));
    }

    @Test
    void toVariable_shouldSendNull_whenTimeEstimateIsExplicitlyNull() {
        final GitLabMergeRequestUpdateInput input = GitLabMergeRequestUpdateInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .timeEstimate(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("timeEstimate", null);
    }

    @Test
    void toVariable_shouldSendNull_whenMergeAfterIsExplicitlyNull() {
        final GitLabMergeRequestUpdateInput input = GitLabMergeRequestUpdateInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .mergeAfter(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("mergeAfter", null);
    }

    @Test
    void toVariable_shouldSendNull_whenMergeBeforeIsExplicitlyNull() {
        final GitLabMergeRequestUpdateInput input = GitLabMergeRequestUpdateInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .mergeBefore(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("mergeBefore", null);
    }
}
