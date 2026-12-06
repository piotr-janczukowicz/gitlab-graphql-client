package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBudgetCapUserOverrideInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabBudgetCapUserOverrideInput input =
                GitLabBudgetCapUserOverrideInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabBudgetCapUserOverrideInput input = GitLabBudgetCapUserOverrideInputBuilder.builder()
                .userId("x")
                .username("x")
                .cap(1.5)
                .enabled(true)
                .dailyCap(1.5)
                .dailyEnabled(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("userId", "x"),
                        entry("username", "x"),
                        entry("cap", 1.5),
                        entry("enabled", true),
                        entry("dailyCap", 1.5),
                        entry("dailyEnabled", true));
    }
}
