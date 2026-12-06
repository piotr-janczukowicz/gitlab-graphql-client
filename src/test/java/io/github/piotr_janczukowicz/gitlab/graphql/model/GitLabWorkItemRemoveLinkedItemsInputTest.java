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
class GitLabWorkItemRemoveLinkedItemsInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabWorkItemRemoveLinkedItemsInputBuilder builder = GitLabWorkItemRemoveLinkedItemsInputBuilder.builder(
                        ModelCatalogFixtures.workItemRemoveLinkedItemsInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenWorkItemsIdsIsNull() {
        final GitLabWorkItemRemoveLinkedItemsInputBuilder builder = GitLabWorkItemRemoveLinkedItemsInputBuilder.builder(
                        ModelCatalogFixtures.workItemRemoveLinkedItemsInput())
                .workItemsIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("workItemsIds");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemRemoveLinkedItemsInput input = GitLabWorkItemRemoveLinkedItemsInputBuilder.builder()
                .id("x")
                .workItemsIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("workItemsIds", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemRemoveLinkedItemsInput input = GitLabWorkItemRemoveLinkedItemsInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .workItemsIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("id", "x"), entry("workItemsIds", List.of("x")));
    }
}
