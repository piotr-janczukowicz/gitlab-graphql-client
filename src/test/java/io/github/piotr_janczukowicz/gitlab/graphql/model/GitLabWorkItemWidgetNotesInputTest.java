package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetNotesInputTest {

    @Test
    void constructor_shouldRefuseNull_whenDiscussionLockedIsNull() {
        final GitLabWorkItemWidgetNotesInputBuilder builder = GitLabWorkItemWidgetNotesInputBuilder.builder(
                        ModelCatalogFixtures.workItemWidgetNotesInput())
                .discussionLocked(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("discussionLocked");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemWidgetNotesInput input = GitLabWorkItemWidgetNotesInputBuilder.builder()
                .discussionLocked(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("discussionLocked", true));
    }
}
