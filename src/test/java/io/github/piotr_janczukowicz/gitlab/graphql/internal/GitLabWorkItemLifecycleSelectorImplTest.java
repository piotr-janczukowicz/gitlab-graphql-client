package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusCategoryEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemLifecycleSelectorImplTest {

    private static final String RESPONSE = "{" + "\"defaultClosedStatus\":{\"category\": \"TRIAGE\"}" + ","
            + "\"defaultDuplicateStatus\":{\"category\": \"TRIAGE\"}" + ","
            + "\"defaultOpenStatus\":{\"category\": \"TRIAGE\"}" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"statusCounts\":[{\"count\": \"x\"}]" + "," + "\"statuses\":[{\"category\": \"TRIAGE\"}]" + ","
            + "\"workItemTypes\":[{\"archived\": true}]" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemLifecycleSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.defaultClosedStatus(GitLabWorkItemStatusSelector::category));
        values.add(selector.defaultDuplicateStatus(GitLabWorkItemStatusSelector::category));
        values.add(selector.defaultOpenStatus(GitLabWorkItemStatusSelector::category));
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.statusCounts(GitLabWorkItemStatusCountSelector::count));
        values.add(selector.statuses(GitLabWorkItemStatusSelector::category));
        values.add(selector.workItemTypes(GitLabWorkItemTypeSelector::archived));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemLifecycleSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemLifecycleSelectorImpl::new,
                GitLabWorkItemLifecycleSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabWorkItemStatusCategoryEnum.TRIAGE,
                        GitLabWorkItemStatusCategoryEnum.TRIAGE,
                        GitLabWorkItemStatusCategoryEnum.TRIAGE,
                        "x",
                        "x",
                        List.of("x"),
                        List.of(GitLabWorkItemStatusCategoryEnum.TRIAGE),
                        List.of(true));
    }
}
