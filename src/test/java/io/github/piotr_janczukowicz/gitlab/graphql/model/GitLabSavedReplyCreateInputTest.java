package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSavedReplyCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabSavedReplyCreateInputBuilder builder = GitLabSavedReplyCreateInputBuilder.builder(
                        ModelCatalogFixtures.savedReplyCreateInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenContentIsNull() {
        final GitLabSavedReplyCreateInputBuilder builder = GitLabSavedReplyCreateInputBuilder.builder(
                        ModelCatalogFixtures.savedReplyCreateInput())
                .content(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("content");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSavedReplyCreateInput input = GitLabSavedReplyCreateInputBuilder.builder()
                .name("x")
                .content("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"), entry("content", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSavedReplyCreateInput input = GitLabSavedReplyCreateInputBuilder.builder()
                .clientMutationId("x")
                .name("x")
                .content("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("name", "x"), entry("content", "x"));
    }
}
