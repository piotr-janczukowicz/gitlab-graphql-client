package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAwardEmojiRemoveInputTest {

    @Test
    void constructor_shouldRefuseNull_whenAwardableIdIsNull() {
        final GitLabAwardEmojiRemoveInputBuilder builder = GitLabAwardEmojiRemoveInputBuilder.builder(
                        ModelCatalogFixtures.awardEmojiRemoveInput())
                .awardableId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("awardableId");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabAwardEmojiRemoveInputBuilder builder = GitLabAwardEmojiRemoveInputBuilder.builder(
                        ModelCatalogFixtures.awardEmojiRemoveInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAwardEmojiRemoveInput input = GitLabAwardEmojiRemoveInputBuilder.builder()
                .awardableId("x")
                .name("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("awardableId", "x"), entry("name", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAwardEmojiRemoveInput input = GitLabAwardEmojiRemoveInputBuilder.builder()
                .clientMutationId("x")
                .awardableId("x")
                .name("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("awardableId", "x"), entry("name", "x"));
    }
}
