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
class GitLabSastFalsePositiveConfigurationSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"cweClasses\":[\"x\"]" + "," + "\"runMode\":\"MANUAL\"" + "," + "\"severityLevel\":\"INFO\"" + "}";

    private static List<Object> readWithArguments(final GitLabSastFalsePositiveConfigurationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cweClasses());
        values.add(selector.runMode());
        values.add(selector.severityLevel());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSastFalsePositiveConfigurationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSastFalsePositiveConfigurationSelectorImpl::new,
                GitLabSastFalsePositiveConfigurationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of("x"), GitLabSecurityScanProfileRunMode.MANUAL, GitLabVulnerabilitySeverity.INFO);
    }
}
