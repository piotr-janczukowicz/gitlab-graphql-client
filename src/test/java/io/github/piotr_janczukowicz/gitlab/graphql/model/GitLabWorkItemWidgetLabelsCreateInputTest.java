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
class GitLabWorkItemWidgetLabelsCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenLabelIdsIsNull() {
        final GitLabWorkItemWidgetLabelsCreateInputBuilder builder =
                GitLabWorkItemWidgetLabelsCreateInputBuilder.builder(
                                ModelCatalogFixtures.workItemWidgetLabelsCreateInput())
                        .labelIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("labelIds");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemWidgetLabelsCreateInput input = GitLabWorkItemWidgetLabelsCreateInputBuilder.builder()
                .labelIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("labelIds", List.of("x")));
    }
}
