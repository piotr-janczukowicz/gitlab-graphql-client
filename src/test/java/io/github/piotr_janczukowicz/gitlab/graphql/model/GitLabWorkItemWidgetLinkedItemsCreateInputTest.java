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
class GitLabWorkItemWidgetLinkedItemsCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenWorkItemsIdsIsNull() {
        final GitLabWorkItemWidgetLinkedItemsCreateInputBuilder builder =
                GitLabWorkItemWidgetLinkedItemsCreateInputBuilder.builder(
                                ModelCatalogFixtures.workItemWidgetLinkedItemsCreateInput())
                        .workItemsIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("workItemsIds");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemWidgetLinkedItemsCreateInput input =
                GitLabWorkItemWidgetLinkedItemsCreateInputBuilder.builder()
                        .workItemsIds(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("workItemsIds", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemWidgetLinkedItemsCreateInput input =
                GitLabWorkItemWidgetLinkedItemsCreateInputBuilder.builder()
                        .linkType(GitLabWorkItemRelatedLinkType.RELATED)
                        .workItemsIds(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("linkType", "RELATED"), entry("workItemsIds", List.of("x")));
    }
}
