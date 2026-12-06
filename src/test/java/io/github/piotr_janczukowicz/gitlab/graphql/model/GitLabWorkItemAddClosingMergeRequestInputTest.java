package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemAddClosingMergeRequestInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabWorkItemAddClosingMergeRequestInputBuilder builder =
                GitLabWorkItemAddClosingMergeRequestInputBuilder.builder(
                                ModelCatalogFixtures.workItemAddClosingMergeRequestInput())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenMergeRequestReferenceIsNull() {
        final GitLabWorkItemAddClosingMergeRequestInputBuilder builder =
                GitLabWorkItemAddClosingMergeRequestInputBuilder.builder(
                                ModelCatalogFixtures.workItemAddClosingMergeRequestInput())
                        .mergeRequestReference(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("mergeRequestReference");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemAddClosingMergeRequestInput input =
                GitLabWorkItemAddClosingMergeRequestInputBuilder.builder()
                        .id("x")
                        .mergeRequestReference("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("mergeRequestReference", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemAddClosingMergeRequestInput input =
                GitLabWorkItemAddClosingMergeRequestInputBuilder.builder()
                        .clientMutationId("x")
                        .contextNamespacePath("x")
                        .id("x")
                        .mergeRequestReference("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("contextNamespacePath", "x"),
                        entry("id", "x"),
                        entry("mergeRequestReference", "x"));
    }
}
