package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFeatureFlagSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemClosingMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemRelatedBranchSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetDevelopmentSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"closingMergeRequests\":{\"nodes\": [{\"fromMrDescription\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"closingMergeRequestsCount\":1" + ","
            + "\"featureFlags\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"relatedBranches\":{\"nodes\": [{\"comparePath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"relatedMergeRequests\":{\"nodes\": [{\"allowCollaboration\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"type\":\"AGENT_PLAN\"" + "," + "\"willAutoCloseByMergeRequest\":true" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetDevelopmentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.closingMergeRequests(
                Paging.first(1), GitLabWorkItemClosingMergeRequestSelector::fromMrDescription));
        values.add(selector.closingMergeRequestsCount());
        values.add(selector.featureFlags(Paging.first(1), GitLabFeatureFlagSelector::active));
        values.add(selector.relatedBranches(Paging.first(1), GitLabWorkItemRelatedBranchSelector::comparePath));
        values.add(selector.relatedMergeRequests(Paging.first(1), GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.type());
        values.add(selector.willAutoCloseByMergeRequest());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetDevelopmentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetDevelopmentSelectorImpl::new,
                GitLabWorkItemWidgetDevelopmentSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(true), false, null),
                        1,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        GitLabWorkItemWidgetType.AGENT_PLAN,
                        true);
    }
}
