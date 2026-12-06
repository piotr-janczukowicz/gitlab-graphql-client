package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueEscalationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetEscalationStatusSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"escalationStatus\":\"TRIGGERED\"" + "," + "\"type\":\"AGENT_PLAN\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetEscalationStatusSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.escalationStatus());
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetEscalationStatusSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetEscalationStatusSelectorImpl::new,
                GitLabWorkItemWidgetEscalationStatusSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabIssueEscalationStatus.TRIGGERED, GitLabWorkItemWidgetType.AGENT_PLAN);
    }
}
