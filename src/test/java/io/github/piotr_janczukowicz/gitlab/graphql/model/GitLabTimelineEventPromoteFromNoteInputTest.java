package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTimelineEventPromoteFromNoteInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNoteIdIsNull() {
        final GitLabTimelineEventPromoteFromNoteInputBuilder builder =
                GitLabTimelineEventPromoteFromNoteInputBuilder.builder(
                                ModelCatalogFixtures.timelineEventPromoteFromNoteInput())
                        .noteId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("noteId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabTimelineEventPromoteFromNoteInput input = GitLabTimelineEventPromoteFromNoteInputBuilder.builder()
                .noteId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("noteId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabTimelineEventPromoteFromNoteInput input = GitLabTimelineEventPromoteFromNoteInputBuilder.builder()
                .clientMutationId("x")
                .noteId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("noteId", "x"));
    }
}
