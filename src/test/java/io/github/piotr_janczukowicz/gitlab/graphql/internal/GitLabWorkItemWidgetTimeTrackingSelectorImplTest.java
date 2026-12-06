package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTimelogSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetTimeTrackingHumanReadableAttributesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetTimeTrackingSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"humanReadableAttributes\":{\"timeEstimate\": \"x\"}" + "," + "\"timeEstimate\":1" + ","
                    + "\"timelogs\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"totalTimeSpent\":1" + "," + "\"type\":\"AGENT_PLAN\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetTimeTrackingSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.humanReadableAttributes(
                GitLabWorkItemWidgetTimeTrackingHumanReadableAttributesSelector::timeEstimate));
        values.add(selector.timeEstimate());
        values.add(selector.timelogs(Paging.first(1), GitLabWorkItemTimelogSelector::id));
        values.add(selector.totalTimeSpent());
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetTimeTrackingSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetTimeTrackingSelectorImpl::new,
                GitLabWorkItemWidgetTimeTrackingSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x", 1, new Connection<>(List.of("x"), false, null), 1, GitLabWorkItemWidgetType.AGENT_PLAN);
    }
}
