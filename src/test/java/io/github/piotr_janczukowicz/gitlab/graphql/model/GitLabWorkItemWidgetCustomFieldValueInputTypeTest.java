package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetCustomFieldValueInputTypeTest {

    @Test
    void constructor_shouldRefuseNull_whenCustomFieldIdIsNull() {
        final GitLabWorkItemWidgetCustomFieldValueInputTypeBuilder builder =
                GitLabWorkItemWidgetCustomFieldValueInputTypeBuilder.builder(
                                ModelCatalogFixtures.workItemWidgetCustomFieldValueInputType())
                        .customFieldId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("customFieldId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemWidgetCustomFieldValueInputType input =
                GitLabWorkItemWidgetCustomFieldValueInputTypeBuilder.builder()
                        .customFieldId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("customFieldId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemWidgetCustomFieldValueInputType input =
                GitLabWorkItemWidgetCustomFieldValueInputTypeBuilder.builder()
                        .customFieldId("x")
                        .selectedOptionIds(List.of("x"))
                        .numberValue(1.5)
                        .textValue("x")
                        .dateValue(LocalDate.of(2024, 5, 1))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("customFieldId", "x"),
                        entry("selectedOptionIds", List.of("x")),
                        entry("numberValue", 1.5),
                        entry("textValue", "x"),
                        entry("dateValue", "2024-05-01"));
    }
}
