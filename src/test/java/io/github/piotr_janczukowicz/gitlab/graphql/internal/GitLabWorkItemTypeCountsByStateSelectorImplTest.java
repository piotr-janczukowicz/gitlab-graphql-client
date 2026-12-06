package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStateCountsTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemTypeCountsByStateSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"countsByState\":{\"all\": 1}" + "," + "\"workItemType\":{\"archived\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemTypeCountsByStateSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.countsByState(GitLabWorkItemStateCountsTypeSelector::all));
        values.add(selector.workItemType(GitLabWorkItemTypeSelector::archived));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemTypeCountsByStateSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemTypeCountsByStateSelectorImpl::new,
                GitLabWorkItemTypeCountsByStateSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, true);
    }
}
