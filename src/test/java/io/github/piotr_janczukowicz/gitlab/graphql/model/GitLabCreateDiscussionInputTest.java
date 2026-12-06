package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCreateDiscussionInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNoteableIdIsNull() {
        final GitLabCreateDiscussionInputBuilder builder = GitLabCreateDiscussionInputBuilder.builder(
                        ModelCatalogFixtures.createDiscussionInput())
                .noteableId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("noteableId");
    }

    @Test
    void constructor_shouldRefuseNull_whenBodyIsNull() {
        final GitLabCreateDiscussionInputBuilder builder = GitLabCreateDiscussionInputBuilder.builder(
                        ModelCatalogFixtures.createDiscussionInput())
                .body(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("body");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCreateDiscussionInput input = GitLabCreateDiscussionInputBuilder.builder()
                .noteableId("x")
                .body("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("noteableId", "x"), entry("body", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCreateDiscussionInput input = GitLabCreateDiscussionInputBuilder.builder()
                .clientMutationId("x")
                .noteableId("x")
                .body("x")
                .internal(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("noteableId", "x"),
                        entry("body", "x"),
                        entry("internal", true));
    }
}
