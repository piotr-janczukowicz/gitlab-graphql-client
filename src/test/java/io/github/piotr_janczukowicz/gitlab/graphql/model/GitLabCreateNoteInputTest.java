package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCreateNoteInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNoteableIdIsNull() {
        final GitLabCreateNoteInputBuilder builder = GitLabCreateNoteInputBuilder.builder(
                        ModelCatalogFixtures.createNoteInput())
                .noteableId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("noteableId");
    }

    @Test
    void constructor_shouldRefuseNull_whenBodyIsNull() {
        final GitLabCreateNoteInputBuilder builder = GitLabCreateNoteInputBuilder.builder(
                        ModelCatalogFixtures.createNoteInput())
                .body(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("body");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCreateNoteInput input =
                GitLabCreateNoteInputBuilder.builder().noteableId("x").body("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("noteableId", "x"), entry("body", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCreateNoteInput input = GitLabCreateNoteInputBuilder.builder()
                .clientMutationId("x")
                .noteableId("x")
                .body("x")
                .internal(true)
                .discussionId("x")
                .mergeRequestDiffHeadSha("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("noteableId", "x"),
                        entry("body", "x"),
                        entry("internal", true),
                        entry("discussionId", "x"),
                        entry("mergeRequestDiffHeadSha", "x"));
    }
}
