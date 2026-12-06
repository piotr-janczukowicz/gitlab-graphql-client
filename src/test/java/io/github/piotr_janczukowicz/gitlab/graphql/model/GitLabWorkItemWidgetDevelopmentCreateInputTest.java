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
class GitLabWorkItemWidgetDevelopmentCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenMergeRequestIdsIsNull() {
        final GitLabWorkItemWidgetDevelopmentCreateInputBuilder builder =
                GitLabWorkItemWidgetDevelopmentCreateInputBuilder.builder(
                                ModelCatalogFixtures.workItemWidgetDevelopmentCreateInput())
                        .mergeRequestIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("mergeRequestIds");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemWidgetDevelopmentCreateInput input =
                GitLabWorkItemWidgetDevelopmentCreateInputBuilder.builder()
                        .mergeRequestIds(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("mergeRequestIds", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemWidgetDevelopmentCreateInput input =
                GitLabWorkItemWidgetDevelopmentCreateInputBuilder.builder()
                        .linkType(GitLabMergeRequestWorkItemLinkType.CLOSES)
                        .mergeRequestIds(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("linkType", "CLOSES"), entry("mergeRequestIds", List.of("x")));
    }
}
