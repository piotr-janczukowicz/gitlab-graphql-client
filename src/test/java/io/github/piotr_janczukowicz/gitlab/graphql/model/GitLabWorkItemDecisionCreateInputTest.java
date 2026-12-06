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
class GitLabWorkItemDecisionCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenWorkItemIdIsNull() {
        final GitLabWorkItemDecisionCreateInputBuilder builder = GitLabWorkItemDecisionCreateInputBuilder.builder(
                        ModelCatalogFixtures.workItemDecisionCreateInput())
                .workItemId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("workItemId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemDecisionCreateInput input = GitLabWorkItemDecisionCreateInputBuilder.builder()
                .workItemId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("workItemId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemDecisionCreateInput input = GitLabWorkItemDecisionCreateInputBuilder.builder()
                .clientMutationId("x")
                .workItemId("x")
                .question("x")
                .title("x")
                .description("x")
                .discussionId("x")
                .sourceLink("x")
                .resolution(GitLabWorkItemDecisionResolutionInputBuilder.builder()
                        .decision("x")
                        .build())
                .options(List.of(GitLabWorkItemDecisionOptionInputBuilder.builder()
                        .content("x")
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("workItemId", "x"),
                        entry("question", "x"),
                        entry("title", "x"),
                        entry("description", "x"),
                        entry("discussionId", "x"),
                        entry("sourceLink", "x"),
                        entry("resolution", Map.ofEntries(entry("decision", "x"))),
                        entry("options", List.of(Map.ofEntries(entry("content", "x")))));
    }
}
