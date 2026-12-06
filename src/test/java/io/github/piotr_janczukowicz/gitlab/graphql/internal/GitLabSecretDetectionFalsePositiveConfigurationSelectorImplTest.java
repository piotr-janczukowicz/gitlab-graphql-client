package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileRunMode;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverity;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecretDetectionFalsePositiveConfigurationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"runMode\":\"MANUAL\"" + "," + "\"severityLevel\":\"INFO\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabSecretDetectionFalsePositiveConfigurationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.runMode());
        values.add(selector.severityLevel());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecretDetectionFalsePositiveConfigurationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecretDetectionFalsePositiveConfigurationSelectorImpl::new,
                GitLabSecretDetectionFalsePositiveConfigurationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabSecurityScanProfileRunMode.MANUAL, GitLabVulnerabilitySeverity.INFO);
    }
}
