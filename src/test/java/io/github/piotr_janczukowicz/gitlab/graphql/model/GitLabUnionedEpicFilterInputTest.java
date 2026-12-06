package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUnionedEpicFilterInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUnionedEpicFilterInput input =
                GitLabUnionedEpicFilterInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUnionedEpicFilterInput input = GitLabUnionedEpicFilterInputBuilder.builder()
                .labelName(List.of("x"))
                .labelNames(List.of("x"))
                .authorUsername(List.of("x"))
                .authorUsernames(List.of("x"))
                .customField(List.of(GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder.builder()
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("labelName", List.of("x")),
                        entry("labelNames", List.of("x")),
                        entry("authorUsername", List.of("x")),
                        entry("authorUsernames", List.of("x")),
                        entry("customField", List.of(Map.ofEntries())));
    }
}
