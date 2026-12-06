package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetHierarchyUpdateInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemWidgetHierarchyUpdateInput input =
                GitLabWorkItemWidgetHierarchyUpdateInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemWidgetHierarchyUpdateInput input = GitLabWorkItemWidgetHierarchyUpdateInputBuilder.builder()
                .adjacentWorkItemId("x")
                .childrenIds(List.of("x"))
                .parentId(OptionalNull.of("x"))
                .relativePosition(GitLabRelativePositionType.BEFORE)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("adjacentWorkItemId", "x"),
                        entry("childrenIds", List.of("x")),
                        entry("parentId", "x"),
                        entry("relativePosition", "BEFORE"));
    }

    @Test
    void toVariable_shouldSendNull_whenParentIdIsExplicitlyNull() {
        final GitLabWorkItemWidgetHierarchyUpdateInput input = GitLabWorkItemWidgetHierarchyUpdateInputBuilder.builder()
                .parentId(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("parentId", null);
    }
}
