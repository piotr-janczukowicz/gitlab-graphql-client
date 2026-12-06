package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRunnerUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabRunnerUpdateInputBuilder builder = GitLabRunnerUpdateInputBuilder.builder(
                        ModelCatalogFixtures.runnerUpdateInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabRunnerUpdateInput input =
                GitLabRunnerUpdateInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabRunnerUpdateInput input = GitLabRunnerUpdateInputBuilder.builder()
                .clientMutationId("x")
                .description("x")
                .maintenanceNote("x")
                .maximumTimeout(1)
                .accessLevel(GitLabCiRunnerAccessLevel.NOT_PROTECTED)
                .paused(true)
                .locked(true)
                .runUntagged(true)
                .tagList(List.of("x"))
                .id("x")
                .active(true)
                .associatedProjects(List.of("x"))
                .publicProjectsMinutesCostFactor(1.5)
                .privateProjectsMinutesCostFactor(1.5)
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
                        entry("id", "x"),
                        entry("active", true),
                        entry("associatedProjects", List.of("x")),
                        entry("publicProjectsMinutesCostFactor", 1.5),
                        entry("privateProjectsMinutesCostFactor", 1.5));
    }
}
