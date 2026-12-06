package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodeQualityDegradationSeverity;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCodequalityReportsComparerReportDegradationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"description\":\"x\"" + "," + "\"engineName\":\"x\"" + ","
            + "\"filePath\":\"x\"" + "," + "\"fingerprint\":\"x\"" + "," + "\"line\":1" + ","
            + "\"severity\":\"BLOCKER\"" + "," + "\"webUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabCodequalityReportsComparerReportDegradationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.description());
        values.add(selector.engineName());
        values.add(selector.filePath());
        values.add(selector.fingerprint());
        values.add(selector.line());
        values.add(selector.severity());
        values.add(selector.webUrl());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCodequalityReportsComparerReportDegradationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCodequalityReportsComparerReportDegradationSelectorImpl::new,
                GitLabCodequalityReportsComparerReportDegradationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", 1, GitLabCodeQualityDegradationSeverity.BLOCKER, "x");
    }
}
