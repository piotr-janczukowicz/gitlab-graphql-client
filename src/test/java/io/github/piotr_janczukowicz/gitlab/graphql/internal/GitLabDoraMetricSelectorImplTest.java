package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDoraMetricSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"changeFailureRate\":1.5" + "," + "\"date\":\"x\"" + "," + "\"deploymentFrequency\":1.5" + ","
                    + "\"leadTimeForChanges\":1.5" + "," + "\"timeToRestoreService\":1.5" + "}";

    private static List<Object> readWithArguments(final GitLabDoraMetricSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.changeFailureRate());
        values.add(selector.date());
        values.add(selector.deploymentFrequency());
        values.add(selector.leadTimeForChanges());
        values.add(selector.timeToRestoreService());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDoraMetricSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabDoraMetricSelectorImpl::new, GitLabDoraMetricSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, "x", 1.5, 1.5, 1.5);
    }
}
