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
class GitLabWorkItemDecisionResolveInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabWorkItemDecisionResolveInputBuilder builder = GitLabWorkItemDecisionResolveInputBuilder.builder(
                        ModelCatalogFixtures.workItemDecisionResolveInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemDecisionResolveInput input =
                GitLabWorkItemDecisionResolveInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemDecisionResolveInput input = GitLabWorkItemDecisionResolveInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .resolutionRationale("x")
                .selectedOptionIds(List.of("x"))
                .resolvingNoteId("x")
                .selectedOptionContent("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("resolutionRationale", "x"),
                        entry("selectedOptionIds", List.of("x")),
                        entry("resolvingNoteId", "x"),
                        entry("selectedOptionContent", "x"));
    }
}
