package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRecentlyViewedItemUnionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"blocked\":true" + "," + "\"__typename\":\"Epic\"" + "}";

    private static List<Object> readWithArguments(final GitLabRecentlyViewedItemUnionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(GitLabEpicSelector.class, GitLabEpicSelector::blocked));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabRecentlyViewedItemUnionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabRecentlyViewedItemUnionSelectorImpl::new,
                GitLabRecentlyViewedItemUnionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true);
    }
}
