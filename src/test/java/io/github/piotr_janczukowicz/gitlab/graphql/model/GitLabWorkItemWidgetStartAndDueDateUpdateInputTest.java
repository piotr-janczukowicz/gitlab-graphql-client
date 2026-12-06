package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetStartAndDueDateUpdateInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemWidgetStartAndDueDateUpdateInput input =
                GitLabWorkItemWidgetStartAndDueDateUpdateInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemWidgetStartAndDueDateUpdateInput input =
                GitLabWorkItemWidgetStartAndDueDateUpdateInputBuilder.builder()
                        .dueDate(LocalDate.of(2024, 5, 1))
                        .startDate(LocalDate.of(2024, 5, 1))
                        .isFixed(true)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("dueDate", "2024-05-01"), entry("startDate", "2024-05-01"), entry("isFixed", true));
    }
}
