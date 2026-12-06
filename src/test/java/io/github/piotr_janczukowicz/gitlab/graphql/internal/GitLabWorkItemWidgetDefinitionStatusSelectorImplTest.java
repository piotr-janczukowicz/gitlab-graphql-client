package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusCategoryEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetDefinitionStatusSelectorImplTest {

    private static final String RESPONSE = "{" + "\"allowedStatuses\":[{\"category\": \"TRIAGE\"}]" + ","
            + "\"defaultClosedStatus\":{\"category\": \"TRIAGE\"}" + ","
            + "\"defaultOpenStatus\":{\"category\": \"TRIAGE\"}" + "," + "\"type\":\"AGENT_PLAN\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetDefinitionStatusSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allowedStatuses(GitLabWorkItemStatusSelector::category));
        values.add(selector.defaultClosedStatus(GitLabWorkItemStatusSelector::category));
        values.add(selector.defaultOpenStatus(GitLabWorkItemStatusSelector::category));
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetDefinitionStatusSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetDefinitionStatusSelectorImpl::new,
                GitLabWorkItemWidgetDefinitionStatusSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of(GitLabWorkItemStatusCategoryEnum.TRIAGE),
                        GitLabWorkItemStatusCategoryEnum.TRIAGE,
                        GitLabWorkItemStatusCategoryEnum.TRIAGE,
                        GitLabWorkItemWidgetType.AGENT_PLAN);
    }
}
