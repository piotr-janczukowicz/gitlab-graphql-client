package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomFieldSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetCustomFieldsCustomFieldValuesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetCustomFieldsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"customFieldValues\":[{\"customField\": {\"active\": true}}]" + ","
            + "\"type\":\"AGENT_PLAN\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetCustomFieldsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.customFieldValues(
                GitLabWorkItemWidgetCustomFieldsCustomFieldValuesFilterBuilder.builder()
                        .customFieldIds(List.of("x"))
                        .build(),
                child -> child.customField(GitLabCustomFieldSelector::active)));
        values.add(selector.type());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabWorkItemWidgetCustomFieldsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.customFieldValues(child -> child.customField(GitLabCustomFieldSelector::active)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetCustomFieldsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetCustomFieldsSelectorImpl::new,
                GitLabWorkItemWidgetCustomFieldsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(true), GitLabWorkItemWidgetType.AGENT_PLAN);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetCustomFieldsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetCustomFieldsSelectorImpl::new,
                GitLabWorkItemWidgetCustomFieldsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(List.of(true));
    }
}
