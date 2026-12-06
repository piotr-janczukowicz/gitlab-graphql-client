package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserContributionDaySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserContributionCalendarSelectorImplTest {

    private static final String RESPONSE = "{" + "\"days\":[{\"count\": 1}]" + "," + "\"timezone\":\"x\"" + ","
            + "\"totalCount\":1" + "," + "\"utcOffset\":1" + "}";

    private static List<Object> readWithArguments(final GitLabUserContributionCalendarSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.days(GitLabUserContributionDaySelector::count));
        values.add(selector.timezone());
        values.add(selector.totalCount());
        values.add(selector.utcOffset());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUserContributionCalendarSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabUserContributionCalendarSelectorImpl::new,
                GitLabUserContributionCalendarSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(1), "x", 1, 1);
    }
}
