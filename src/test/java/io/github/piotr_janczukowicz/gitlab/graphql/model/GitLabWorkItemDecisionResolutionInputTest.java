package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemDecisionResolutionInputTest {

    @Test
    void constructor_shouldRefuseNull_whenDecisionIsNull() {
        final GitLabWorkItemDecisionResolutionInputBuilder builder =
                GitLabWorkItemDecisionResolutionInputBuilder.builder(
                                ModelCatalogFixtures.workItemDecisionResolutionInput())
                        .decision(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("decision");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemDecisionResolutionInput input = GitLabWorkItemDecisionResolutionInputBuilder.builder()
                .decision("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("decision", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemDecisionResolutionInput input = GitLabWorkItemDecisionResolutionInputBuilder.builder()
                .decision("x")
                .rationale("x")
                .resolvedById("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("decision", "x"), entry("rationale", "x"), entry("resolvedById", "x"));
    }
}
