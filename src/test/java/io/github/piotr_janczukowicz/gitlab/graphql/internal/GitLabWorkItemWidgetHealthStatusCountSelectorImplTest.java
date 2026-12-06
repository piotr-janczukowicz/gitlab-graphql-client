package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabHealthStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetHealthStatusCountSelectorImplTest {

    private static final String RESPONSE = "{" + "\"count\":1" + "," + "\"healthStatus\":\"onTrack\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetHealthStatusCountSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.count());
        values.add(selector.healthStatus());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetHealthStatusCountSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetHealthStatusCountSelectorImpl::new,
                GitLabWorkItemWidgetHealthStatusCountSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, GitLabHealthStatus.ON_TRACK);
    }
}
