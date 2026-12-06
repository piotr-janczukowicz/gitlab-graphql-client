package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabNamespaceAvailableFeaturesSelectorImplTest {

    private static final String RESPONSE = "{" + "\"hasBlockedIssuesFeature\":true" + ","
            + "\"hasCustomFieldsFeature\":true" + "," + "\"hasDesignManagementFeature\":true" + ","
            + "\"hasDuoRemoteFlowsFeature\":true" + "," + "\"hasEpicsFeature\":true" + ","
            + "\"hasGroupBulkEditFeature\":true" + "," + "\"hasIssuableHealthStatusFeature\":true" + ","
            + "\"hasIssueWeightsFeature\":true" + "," + "\"hasIterationsFeature\":true" + ","
            + "\"hasLinkedItemsEpicsFeature\":true" + "," + "\"hasOkrsFeature\":true" + ","
            + "\"hasQualityManagementFeature\":true" + "," + "\"hasScopedLabelsFeature\":true" + ","
            + "\"hasSubepicsFeature\":true" + "," + "\"hasWorkItemStatusFeature\":true" + "}";

    private static List<Object> readWithArguments(final GitLabNamespaceAvailableFeaturesSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.hasBlockedIssuesFeature());
        values.add(selector.hasCustomFieldsFeature());
        values.add(selector.hasDesignManagementFeature());
        values.add(selector.hasDuoRemoteFlowsFeature());
        values.add(selector.hasEpicsFeature());
        values.add(selector.hasGroupBulkEditFeature());
        values.add(selector.hasIssuableHealthStatusFeature());
        values.add(selector.hasIssueWeightsFeature());
        values.add(selector.hasIterationsFeature());
        values.add(selector.hasLinkedItemsEpicsFeature());
        values.add(selector.hasOkrsFeature());
        values.add(selector.hasQualityManagementFeature());
        values.add(selector.hasScopedLabelsFeature());
        values.add(selector.hasSubepicsFeature());
        values.add(selector.hasWorkItemStatusFeature());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabNamespaceAvailableFeaturesSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabNamespaceAvailableFeaturesSelectorImpl::new,
                GitLabNamespaceAvailableFeaturesSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true, true, true, true, true, true, true, true, true, true, true, true, true, true, true);
    }
}
