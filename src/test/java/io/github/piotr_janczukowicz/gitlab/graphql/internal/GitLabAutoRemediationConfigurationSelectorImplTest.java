package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileUpgradePolicy;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverity;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAutoRemediationConfigurationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"batchUpdates\":true" + "," + "\"cooldown\":1" + ","
            + "\"enabled\":true" + "," + "\"maxUpdatesPerBatch\":1" + "," + "\"openMergeRequestsLimit\":1" + ","
            + "\"runnerTags\":[\"x\"]" + "," + "\"severityLevel\":\"INFO\"" + "," + "\"upgradePolicy\":\"PATCH\"" + "}";

    private static List<Object> readWithArguments(final GitLabAutoRemediationConfigurationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.batchUpdates());
        values.add(selector.cooldown());
        values.add(selector.enabled());
        values.add(selector.maxUpdatesPerBatch());
        values.add(selector.openMergeRequestsLimit());
        values.add(selector.runnerTags());
        values.add(selector.severityLevel());
        values.add(selector.upgradePolicy());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAutoRemediationConfigurationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAutoRemediationConfigurationSelectorImpl::new,
                GitLabAutoRemediationConfigurationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        1,
                        true,
                        1,
                        1,
                        List.of("x"),
                        GitLabVulnerabilitySeverity.INFO,
                        GitLabSecurityScanProfileUpgradePolicy.PATCH);
    }
}
