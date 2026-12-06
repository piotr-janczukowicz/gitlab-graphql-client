package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomFieldSelectOptionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomFieldSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemSelectFieldValueSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"customField\":{\"active\": true}" + "," + "\"selectedOptions\":[{\"id\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemSelectFieldValueSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.customField(GitLabCustomFieldSelector::active));
        values.add(selector.selectedOptions(GitLabCustomFieldSelectOptionSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemSelectFieldValueSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemSelectFieldValueSelectorImpl::new,
                GitLabWorkItemSelectFieldValueSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, List.of("x"));
    }
}
