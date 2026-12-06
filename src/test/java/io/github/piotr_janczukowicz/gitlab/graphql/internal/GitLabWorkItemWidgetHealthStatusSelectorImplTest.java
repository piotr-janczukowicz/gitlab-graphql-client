package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabHealthStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetHealthStatusCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetHealthStatusSelectorImplTest {

    private static final String RESPONSE = "{" + "\"healthStatus\":\"onTrack\"" + ","
            + "\"rolledUpHealthStatus\":[{\"count\": 1}]" + "," + "\"type\":\"AGENT_PLAN\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetHealthStatusSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.healthStatus());
        values.add(selector.rolledUpHealthStatus(GitLabWorkItemWidgetHealthStatusCountSelector::count));
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetHealthStatusSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetHealthStatusSelectorImpl::new,
                GitLabWorkItemWidgetHealthStatusSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(GitLabHealthStatus.ON_TRACK, List.of(1), GitLabWorkItemWidgetType.AGENT_PLAN);
    }
}
