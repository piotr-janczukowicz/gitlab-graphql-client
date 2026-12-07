package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoContextExclusionSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectSettingSelectorImplTest {

    private static final String RESPONSE = "{" + "\"aiAuditEventsStorageEnabled\":true" + ","
            + "\"aiGovernanceDapDashboardEnabled\":true" + "," + "\"aiGovernanceExternalAgentsDashboardEnabled\":true"
            + "," + "\"aiGovernanceMcpAuditingEnabled\":true" + "," + "\"duoAutoModeEnabled\":true" + ","
            + "\"duoContextExclusionSettings\":{\"exclusionRules\": [\"x\"]}" + "," + "\"duoFeaturesEnabled\":true"
            + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"toolApprovalForSessionEnabled\":true"
            + "," + "\"webBasedCommitSigningEnabled\":true" + "}";

    private static List<Object> readWithArguments(final GitLabProjectSettingSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.aiAuditEventsStorageEnabled());
        values.add(selector.aiGovernanceDapDashboardEnabled());
        values.add(selector.aiGovernanceExternalAgentsDashboardEnabled());
        values.add(selector.aiGovernanceMcpAuditingEnabled());
        values.add(selector.duoAutoModeEnabled());
        values.add(selector.duoContextExclusionSettings(GitLabDuoContextExclusionSettingsSelector::exclusionRules));
        values.add(selector.duoFeaturesEnabled());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.toolApprovalForSessionEnabled());
        values.add(selector.webBasedCommitSigningEnabled());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProjectSettingSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProjectSettingSelectorImpl::new,
                GitLabProjectSettingSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true, true, true, List.of("x"), true, 1.5, true, true);
    }
}
