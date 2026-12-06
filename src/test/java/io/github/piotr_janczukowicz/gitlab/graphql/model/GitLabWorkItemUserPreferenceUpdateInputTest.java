package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemUserPreferenceUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNamespacePathIsNull() {
        final GitLabWorkItemUserPreferenceUpdateInputBuilder builder =
                GitLabWorkItemUserPreferenceUpdateInputBuilder.builder(
                                ModelCatalogFixtures.workItemUserPreferenceUpdateInput())
                        .namespacePath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("namespacePath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemUserPreferenceUpdateInput input = GitLabWorkItemUserPreferenceUpdateInputBuilder.builder()
                .namespacePath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("namespacePath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemUserPreferenceUpdateInput input = GitLabWorkItemUserPreferenceUpdateInputBuilder.builder()
                .clientMutationId("x")
                .namespacePath("x")
                .workItemTypeId("x")
                .sort(GitLabWorkItemSort.CLOSED_AT_ASC)
                .displaySettings(GitLabJson.of("text"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("namespacePath", "x"),
                        entry("workItemTypeId", "x"),
                        entry("sort", "CLOSED_AT_ASC"),
                        entry("displaySettings", GitLabJson.of("text")));
    }
}
