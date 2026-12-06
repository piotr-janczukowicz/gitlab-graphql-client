package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemResolveDiscussionsInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNoteableIdIsNull() {
        final GitLabWorkItemResolveDiscussionsInputBuilder builder =
                GitLabWorkItemResolveDiscussionsInputBuilder.builder(
                                ModelCatalogFixtures.workItemResolveDiscussionsInput())
                        .noteableId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("noteableId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemResolveDiscussionsInput input = GitLabWorkItemResolveDiscussionsInputBuilder.builder()
                .noteableId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("noteableId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemResolveDiscussionsInput input = GitLabWorkItemResolveDiscussionsInputBuilder.builder()
                .discussionId("x")
                .noteableId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("discussionId", "x"), entry("noteableId", "x"));
    }
}
