package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetCustomFieldFilterInputTypeTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemWidgetCustomFieldFilterInputType input =
                GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemWidgetCustomFieldFilterInputType input =
                GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder.builder()
                        .customFieldId("x")
                        .customFieldName("x")
                        .selectedOptionIds(List.of("x"))
                        .selectedOptionValues(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("customFieldId", "x"),
                        entry("customFieldName", "x"),
                        entry("selectedOptionIds", List.of("x")),
                        entry("selectedOptionValues", List.of("x")));
    }
}
