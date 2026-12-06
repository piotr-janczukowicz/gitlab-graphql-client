package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetStartAndDueDateSelectorImplTest {

    private static final String RESPONSE = "{" + "\"dueDate\":\"2024-05-01\"" + ","
            + "\"dueDateSourcingMilestone\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"dueDateSourcingWorkItem\":{\"archived\": true}" + "," + "\"isFixed\":true" + "," + "\"rollUp\":true"
            + "," + "\"startDate\":\"2024-05-01\"" + ","
            + "\"startDateSourcingMilestone\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"startDateSourcingWorkItem\":{\"archived\": true}" + "," + "\"type\":\"AGENT_PLAN\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetStartAndDueDateSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.dueDate());
        values.add(selector.dueDateSourcingMilestone(GitLabMilestoneSelector::createdAt));
        values.add(selector.dueDateSourcingWorkItem(GitLabWorkItemSelector::archived));
        values.add(selector.isFixed());
        values.add(selector.rollUp());
        values.add(selector.startDate());
        values.add(selector.startDateSourcingMilestone(GitLabMilestoneSelector::createdAt));
        values.add(selector.startDateSourcingWorkItem(GitLabWorkItemSelector::archived));
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetStartAndDueDateSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetStartAndDueDateSelectorImpl::new,
                GitLabWorkItemWidgetStartAndDueDateSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        LocalDate.of(2024, 5, 1),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        true,
                        true,
                        LocalDate.of(2024, 5, 1),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        GitLabWorkItemWidgetType.AGENT_PLAN);
    }
}
