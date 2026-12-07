package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWikiPageCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitLabWikiPageCreateInputBuilder builder = GitLabWikiPageCreateInputBuilder.builder(
                        ModelCatalogFixtures.wikiPageCreateInput())
                .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }

    @Test
    void constructor_shouldRefuseNull_whenContentIsNull() {
        final GitLabWikiPageCreateInputBuilder builder = GitLabWikiPageCreateInputBuilder.builder(
                        ModelCatalogFixtures.wikiPageCreateInput())
                .content(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("content");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWikiPageCreateInput input = GitLabWikiPageCreateInputBuilder.builder()
                .title("x")
                .content("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("title", "x"), entry("content", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWikiPageCreateInput input = GitLabWikiPageCreateInputBuilder.builder()
                .clientMutationId("x")
                .projectId("x")
                .title("x")
                .content("x")
                .format(GitLabWikiPageFormat.MARKDOWN)
                .namespaceId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectId", "x"),
                        entry("title", "x"),
                        entry("content", "x"),
                        entry("format", "MARKDOWN"),
                        entry("namespaceId", "x"));
    }
}
