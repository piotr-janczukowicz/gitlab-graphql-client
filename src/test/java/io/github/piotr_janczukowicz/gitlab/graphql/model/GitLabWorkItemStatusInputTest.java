package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemStatusInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemStatusInput input =
                GitLabWorkItemStatusInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemStatusInput input = GitLabWorkItemStatusInputBuilder.builder()
                .id("x")
                .name("x")
                .color("x")
                .description("x")
                .category(GitLabWorkItemStatusCategoryEnum.TRIAGE)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("id", "x"),
                        entry("name", "x"),
                        entry("color", "x"),
                        entry("description", "x"),
                        entry("category", "TRIAGE"));
    }
}
