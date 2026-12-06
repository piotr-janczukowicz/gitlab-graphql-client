package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetAwardEmojiUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenActionIsNull() {
        final GitLabWorkItemWidgetAwardEmojiUpdateInputBuilder builder =
                GitLabWorkItemWidgetAwardEmojiUpdateInputBuilder.builder(
                                ModelCatalogFixtures.workItemWidgetAwardEmojiUpdateInput())
                        .action(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("action");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabWorkItemWidgetAwardEmojiUpdateInputBuilder builder =
                GitLabWorkItemWidgetAwardEmojiUpdateInputBuilder.builder(
                                ModelCatalogFixtures.workItemWidgetAwardEmojiUpdateInput())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemWidgetAwardEmojiUpdateInput input =
                GitLabWorkItemWidgetAwardEmojiUpdateInputBuilder.builder()
                        .action(GitLabWorkItemAwardEmojiUpdateAction.ADD)
                        .name("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("action", "ADD"), entry("name", "x"));
    }
}
