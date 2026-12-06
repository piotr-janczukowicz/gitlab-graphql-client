package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPreviewBillableUserChangeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"newBillableUserCount\":1" + "," + "\"seatsInSubscription\":1" + ","
            + "\"willIncreaseOverage\":true" + "}";

    private static List<Object> readWithArguments(final GitLabPreviewBillableUserChangeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.newBillableUserCount());
        values.add(selector.seatsInSubscription());
        values.add(selector.willIncreaseOverage());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPreviewBillableUserChangeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPreviewBillableUserChangeSelectorImpl::new,
                GitLabPreviewBillableUserChangeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, true);
    }
}
