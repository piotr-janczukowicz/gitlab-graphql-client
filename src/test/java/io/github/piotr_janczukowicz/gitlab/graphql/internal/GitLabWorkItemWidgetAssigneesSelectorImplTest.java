package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabWorkItemWidgetAssigneesSelectorImplTest {

    private static final String RESPONSE = "{" + "\"allowsMultipleAssignees\":true" + ","
            + "\"assignees\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"canInviteMembers\":true" + "," + "\"type\":\"AGENT_PLAN\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetAssigneesSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allowsMultipleAssignees());
        values.add(selector.assignees(Paging.first(1), GitLabUserCoreSelector::active));
        values.add(selector.canInviteMembers());
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetAssigneesSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetAssigneesSelectorImpl::new,
                GitLabWorkItemWidgetAssigneesSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true, new Connection<>(List.of(true), false, null), true, GitLabWorkItemWidgetType.AGENT_PLAN);
    }
}
