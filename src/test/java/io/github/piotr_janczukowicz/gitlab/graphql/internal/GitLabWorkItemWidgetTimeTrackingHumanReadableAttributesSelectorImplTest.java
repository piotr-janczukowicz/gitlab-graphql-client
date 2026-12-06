package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetTimeTrackingHumanReadableAttributesSelectorImplTest {

    private static final String RESPONSE = "{" + "\"timeEstimate\":\"x\"" + "," + "\"totalTimeSpent\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabWorkItemWidgetTimeTrackingHumanReadableAttributesSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.timeEstimate());
        values.add(selector.totalTimeSpent());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetTimeTrackingHumanReadableAttributesSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetTimeTrackingHumanReadableAttributesSelectorImpl::new,
                GitLabWorkItemWidgetTimeTrackingHumanReadableAttributesSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
