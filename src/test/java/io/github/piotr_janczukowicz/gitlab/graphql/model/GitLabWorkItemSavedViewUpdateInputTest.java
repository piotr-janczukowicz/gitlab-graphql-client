package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemSavedViewUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabWorkItemSavedViewUpdateInputBuilder builder = GitLabWorkItemSavedViewUpdateInputBuilder.builder(
                        ModelCatalogFixtures.workItemSavedViewUpdateInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemSavedViewUpdateInput input =
                GitLabWorkItemSavedViewUpdateInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemSavedViewUpdateInput input = GitLabWorkItemSavedViewUpdateInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .name("x")
                .description("x")
                .filters(GitLabWorkItemSavedViewFilterInputBuilder.builder().build())
                .displaySettings(GitLabJson.of("text"))
                .sort(GitLabWorkItemSort.CLOSED_AT_ASC)
                .privateValue(true)
                .isPrivate(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("name", "x"),
                        entry("description", "x"),
                        entry("filters", Map.ofEntries()),
                        entry("displaySettings", GitLabJson.of("text")),
                        entry("sort", "CLOSED_AT_ASC"),
                        entry("private", true),
                        entry("isPrivate", true));
    }
}
