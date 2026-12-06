package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabHierarchyFilterInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabHierarchyFilterInput input =
                GitLabHierarchyFilterInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabHierarchyFilterInput input = GitLabHierarchyFilterInputBuilder.builder()
                .parentIds(List.of("x"))
                .includeDescendantWorkItems(true)
                .parentWildcardId(GitLabWorkItemParentWildcardId.NONE)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("parentIds", List.of("x")),
                        entry("includeDescendantWorkItems", true),
                        entry("parentWildcardId", "NONE"));
    }
}
