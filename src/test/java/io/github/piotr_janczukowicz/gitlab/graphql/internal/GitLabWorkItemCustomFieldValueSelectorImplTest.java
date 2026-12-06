package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomFieldSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDateFieldValueSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemCustomFieldValueSelectorImplTest {

    private static final String RESPONSE = "{" + "\"customField\":{\"active\": true}" + "," + "\"value\":\"2024-05-01\""
            + "," + "\"__typename\":\"WorkItemDateFieldValue\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemCustomFieldValueSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.customField(GitLabCustomFieldSelector::active));
        values.add(
                selector.on(GitLabWorkItemDateFieldValueSelector.class, GitLabWorkItemDateFieldValueSelector::value));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemCustomFieldValueSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemCustomFieldValueSelectorImpl::new,
                GitLabWorkItemCustomFieldValueSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, LocalDate.of(2024, 5, 1));
    }
}
