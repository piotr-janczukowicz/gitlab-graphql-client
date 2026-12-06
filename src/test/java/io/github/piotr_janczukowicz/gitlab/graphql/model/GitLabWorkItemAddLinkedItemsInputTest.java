package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemAddLinkedItemsInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabWorkItemAddLinkedItemsInputBuilder builder = GitLabWorkItemAddLinkedItemsInputBuilder.builder(
                        ModelCatalogFixtures.workItemAddLinkedItemsInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenWorkItemsIdsIsNull() {
        final GitLabWorkItemAddLinkedItemsInputBuilder builder = GitLabWorkItemAddLinkedItemsInputBuilder.builder(
                        ModelCatalogFixtures.workItemAddLinkedItemsInput())
                .workItemsIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("workItemsIds");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemAddLinkedItemsInput input = GitLabWorkItemAddLinkedItemsInputBuilder.builder()
                .id("x")
                .workItemsIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("workItemsIds", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemAddLinkedItemsInput input = GitLabWorkItemAddLinkedItemsInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .linkType(GitLabWorkItemRelatedLinkType.RELATED)
                .workItemsIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("linkType", "RELATED"),
                        entry("workItemsIds", List.of("x")));
    }
}
