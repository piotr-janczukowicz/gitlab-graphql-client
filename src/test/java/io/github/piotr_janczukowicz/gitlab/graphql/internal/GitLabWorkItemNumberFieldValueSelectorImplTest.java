package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomFieldSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemNumberFieldValueSelectorImplTest {

    private static final String RESPONSE = "{" + "\"customField\":{\"active\": true}" + "," + "\"value\":1.5" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemNumberFieldValueSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.customField(GitLabCustomFieldSelector::active));
        values.add(selector.value());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemNumberFieldValueSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemNumberFieldValueSelectorImpl::new,
                GitLabWorkItemNumberFieldValueSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, 1.5);
    }
}
