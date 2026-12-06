package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDiscussionToggleResolveInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabDiscussionToggleResolveInputBuilder builder = GitLabDiscussionToggleResolveInputBuilder.builder(
                        ModelCatalogFixtures.discussionToggleResolveInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenResolveIsNull() {
        final GitLabDiscussionToggleResolveInputBuilder builder = GitLabDiscussionToggleResolveInputBuilder.builder(
                        ModelCatalogFixtures.discussionToggleResolveInput())
                .resolve(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("resolve");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabDiscussionToggleResolveInput input = GitLabDiscussionToggleResolveInputBuilder.builder()
                .id("x")
                .resolve(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("resolve", true));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabDiscussionToggleResolveInput input = GitLabDiscussionToggleResolveInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .resolve(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("id", "x"), entry("resolve", true));
    }
}
