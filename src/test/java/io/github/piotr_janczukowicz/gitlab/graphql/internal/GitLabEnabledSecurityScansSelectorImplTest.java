package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabEnabledSecurityScansSelectorImplTest {

    private static final String RESPONSE = "{" + "\"apiFuzzing\":true" + "," + "\"clusterImageScanning\":true" + ","
            + "\"containerScanning\":true" + "," + "\"coverageFuzzing\":true" + "," + "\"dast\":true" + ","
            + "\"dependencyScanning\":true" + "," + "\"ready\":true" + "," + "\"sarif\":true" + "," + "\"sast\":true"
            + "," + "\"secretDetection\":true" + "}";

    private static List<Object> readWithArguments(final GitLabEnabledSecurityScansSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.apiFuzzing());
        values.add(selector.clusterImageScanning());
        values.add(selector.containerScanning());
        values.add(selector.coverageFuzzing());
        values.add(selector.dast());
        values.add(selector.dependencyScanning());
        values.add(selector.ready());
        values.add(selector.sarif());
        values.add(selector.sast());
        values.add(selector.secretDetection());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabEnabledSecurityScansSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabEnabledSecurityScansSelectorImpl::new,
                GitLabEnabledSecurityScansSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true, true, true, true, true, true, true, true);
    }
}
