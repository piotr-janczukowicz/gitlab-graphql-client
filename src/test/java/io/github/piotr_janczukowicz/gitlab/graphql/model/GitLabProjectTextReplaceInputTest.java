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
class GitLabProjectTextReplaceInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabProjectTextReplaceInputBuilder builder = GitLabProjectTextReplaceInputBuilder.builder(
                        ModelCatalogFixtures.projectTextReplaceInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenReplacementsIsNull() {
        final GitLabProjectTextReplaceInputBuilder builder = GitLabProjectTextReplaceInputBuilder.builder(
                        ModelCatalogFixtures.projectTextReplaceInput())
                .replacements(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("replacements");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabProjectTextReplaceInput input = GitLabProjectTextReplaceInputBuilder.builder()
                .projectPath("x")
                .replacements(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("replacements", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabProjectTextReplaceInput input = GitLabProjectTextReplaceInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .replacements(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("projectPath", "x"), entry("replacements", List.of("x")));
    }
}
