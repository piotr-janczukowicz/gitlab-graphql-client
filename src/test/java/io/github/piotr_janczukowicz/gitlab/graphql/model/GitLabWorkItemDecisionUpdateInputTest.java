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
class GitLabWorkItemDecisionUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabWorkItemDecisionUpdateInputBuilder builder = GitLabWorkItemDecisionUpdateInputBuilder.builder(
                        ModelCatalogFixtures.workItemDecisionUpdateInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemDecisionUpdateInput input =
                GitLabWorkItemDecisionUpdateInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemDecisionUpdateInput input = GitLabWorkItemDecisionUpdateInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .question("x")
                .title("x")
                .description("x")
                .resolutionRationale("x")
                .resolvedById("x")
                .resolvingNoteId("x")
                .discussionId("x")
                .sourceLink("x")
                .options(List.of(GitLabWorkItemDecisionOptionUpdateInputBuilder.builder()
                        .id("x")
                        .build()))
                .selectedOptionContent("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("question", "x"),
                        entry("title", "x"),
                        entry("description", "x"),
                        entry("resolutionRationale", "x"),
                        entry("resolvedById", "x"),
                        entry("resolvingNoteId", "x"),
                        entry("discussionId", "x"),
                        entry("sourceLink", "x"),
                        entry("options", List.of(Map.ofEntries(entry("id", "x")))),
                        entry("selectedOptionContent", "x"));
    }
}
