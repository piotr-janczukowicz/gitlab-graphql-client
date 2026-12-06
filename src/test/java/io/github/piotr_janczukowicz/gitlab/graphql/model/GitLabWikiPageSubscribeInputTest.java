package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWikiPageSubscribeInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabWikiPageSubscribeInputBuilder builder = GitLabWikiPageSubscribeInputBuilder.builder(
                        ModelCatalogFixtures.wikiPageSubscribeInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenSubscribedIsNull() {
        final GitLabWikiPageSubscribeInputBuilder builder = GitLabWikiPageSubscribeInputBuilder.builder(
                        ModelCatalogFixtures.wikiPageSubscribeInput())
                .subscribed(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("subscribed");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWikiPageSubscribeInput input = GitLabWikiPageSubscribeInputBuilder.builder()
                .id("x")
                .subscribed(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("subscribed", true));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWikiPageSubscribeInput input = GitLabWikiPageSubscribeInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .subscribed(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("id", "x"), entry("subscribed", true));
    }
}
