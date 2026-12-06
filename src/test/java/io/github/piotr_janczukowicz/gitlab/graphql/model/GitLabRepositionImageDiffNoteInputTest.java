package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRepositionImageDiffNoteInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabRepositionImageDiffNoteInputBuilder builder = GitLabRepositionImageDiffNoteInputBuilder.builder(
                        ModelCatalogFixtures.repositionImageDiffNoteInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenPositionIsNull() {
        final GitLabRepositionImageDiffNoteInputBuilder builder = GitLabRepositionImageDiffNoteInputBuilder.builder(
                        ModelCatalogFixtures.repositionImageDiffNoteInput())
                .position(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("position");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabRepositionImageDiffNoteInput input = GitLabRepositionImageDiffNoteInputBuilder.builder()
                .id("x")
                .position(GitLabUpdateDiffImagePositionInputBuilder.builder().build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("position", Map.ofEntries()));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabRepositionImageDiffNoteInput input = GitLabRepositionImageDiffNoteInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .position(GitLabUpdateDiffImagePositionInputBuilder.builder().build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("id", "x"), entry("position", Map.ofEntries()));
    }
}
