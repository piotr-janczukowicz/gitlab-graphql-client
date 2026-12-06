package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetDefinitionAssigneesSelectorImplTest {

    private static final String RESPONSE = "{" + "\"allowsMultipleAssignees\":true" + "," + "\"canInviteMembers\":true"
            + "," + "\"type\":\"AGENT_PLAN\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetDefinitionAssigneesSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allowsMultipleAssignees());
        values.add(selector.canInviteMembers());
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetDefinitionAssigneesSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetDefinitionAssigneesSelectorImpl::new,
                GitLabWorkItemWidgetDefinitionAssigneesSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, GitLabWorkItemWidgetType.AGENT_PLAN);
    }
}
