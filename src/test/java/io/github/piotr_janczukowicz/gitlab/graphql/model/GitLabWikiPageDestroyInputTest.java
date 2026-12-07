package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWikiPageDestroyInputTest {

    @Test
    void constructor_shouldRefuseNull_whenSlugIsNull() {
        final GitLabWikiPageDestroyInputBuilder builder = GitLabWikiPageDestroyInputBuilder.builder(
                        ModelCatalogFixtures.wikiPageDestroyInput())
                .slug(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("slug");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWikiPageDestroyInput input =
                GitLabWikiPageDestroyInputBuilder.builder().slug("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("slug", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWikiPageDestroyInput input = GitLabWikiPageDestroyInputBuilder.builder()
                .clientMutationId("x")
                .projectId("x")
                .slug("x")
                .namespaceId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectId", "x"),
                        entry("slug", "x"),
                        entry("namespaceId", "x"));
    }
}
