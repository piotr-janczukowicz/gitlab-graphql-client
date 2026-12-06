package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUpdateImageDiffNoteInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabUpdateImageDiffNoteInputBuilder builder = GitLabUpdateImageDiffNoteInputBuilder.builder(
                        ModelCatalogFixtures.updateImageDiffNoteInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdateImageDiffNoteInput input =
                GitLabUpdateImageDiffNoteInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdateImageDiffNoteInput input = GitLabUpdateImageDiffNoteInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .body("x")
                .position(GitLabUpdateDiffImagePositionInputBuilder.builder().build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("body", "x"),
                        entry("position", Map.ofEntries()));
    }
}
