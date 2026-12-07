package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWikiPageUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenSlugIsNull() {
        final GitLabWikiPageUpdateInputBuilder builder = GitLabWikiPageUpdateInputBuilder.builder(
                        ModelCatalogFixtures.wikiPageUpdateInput())
                .slug(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("slug");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWikiPageUpdateInput input =
                GitLabWikiPageUpdateInputBuilder.builder().slug("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("slug", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWikiPageUpdateInput input = GitLabWikiPageUpdateInputBuilder.builder()
                .clientMutationId("x")
                .projectId("x")
                .slug("x")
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
                        entry("slug", "x"),
                        entry("title", "x"),
                        entry("content", "x"),
                        entry("format", "MARKDOWN"),
                        entry("namespaceId", "x"));
    }
}
