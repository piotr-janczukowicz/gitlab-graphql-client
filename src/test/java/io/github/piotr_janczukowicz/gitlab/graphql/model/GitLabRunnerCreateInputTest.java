package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRunnerCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenRunnerTypeIsNull() {
        final GitLabRunnerCreateInputBuilder builder = GitLabRunnerCreateInputBuilder.builder(
                        ModelCatalogFixtures.runnerCreateInput())
                .runnerType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("runnerType");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabRunnerCreateInput input = GitLabRunnerCreateInputBuilder.builder()
                .runnerType(GitLabCiRunnerType.INSTANCE_TYPE)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("runnerType", "INSTANCE_TYPE"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabRunnerCreateInput input = GitLabRunnerCreateInputBuilder.builder()
                .clientMutationId("x")
                .description("x")
                .maintenanceNote("x")
                .maximumTimeout(1)
                .accessLevel(GitLabCiRunnerAccessLevel.NOT_PROTECTED)
                .paused(true)
                .locked(true)
                .runUntagged(true)
                .tagList(List.of("x"))
                .runnerType(GitLabCiRunnerType.INSTANCE_TYPE)
                .groupId("x")
                .projectId("x")
                .publicProjectsMinutesCostFactor(1.5)
                .privateProjectsMinutesCostFactor(1.5)
                .tokenExpiresAt(Instant.parse("2024-05-01T10:15:30Z"))
                .tokenRotationDeadline(Instant.parse("2024-05-01T10:15:30Z"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("description", "x"),
                        entry("maintenanceNote", "x"),
                        entry("maximumTimeout", 1),
                        entry("accessLevel", "NOT_PROTECTED"),
                        entry("paused", true),
                        entry("locked", true),
                        entry("runUntagged", true),
                        entry("tagList", List.of("x")),
                        entry("runnerType", "INSTANCE_TYPE"),
                        entry("groupId", "x"),
                        entry("projectId", "x"),
                        entry("publicProjectsMinutesCostFactor", 1.5),
                        entry("privateProjectsMinutesCostFactor", 1.5),
                        entry("tokenExpiresAt", "2024-05-01T10:15:30Z"),
                        entry("tokenRotationDeadline", "2024-05-01T10:15:30Z"));
    }
}
