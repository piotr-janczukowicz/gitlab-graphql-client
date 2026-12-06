package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityReportSummarySectionSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityReportSummarySelectorImplTest {

    private static final String RESPONSE = "{" + "\"apiFuzzing\":{\"scannedResourcesCount\": 1}" + ","
            + "\"clusterImageScanning\":{\"scannedResourcesCount\": 1}" + ","
            + "\"containerScanning\":{\"scannedResourcesCount\": 1}" + ","
            + "\"containerScanningForRegistry\":{\"scannedResourcesCount\": 1}" + ","
            + "\"coverageFuzzing\":{\"scannedResourcesCount\": 1}" + "," + "\"dast\":{\"scannedResourcesCount\": 1}"
            + "," + "\"dependencyScanning\":{\"scannedResourcesCount\": 1}" + ","
            + "\"generic\":{\"scannedResourcesCount\": 1}" + "," + "\"sarif\":{\"scannedResourcesCount\": 1}" + ","
            + "\"sast\":{\"scannedResourcesCount\": 1}" + "," + "\"secretDetection\":{\"scannedResourcesCount\": 1}"
            + "}";

    private static List<Object> readWithArguments(final GitLabSecurityReportSummarySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.apiFuzzing(GitLabSecurityReportSummarySectionSelector::scannedResourcesCount));
        values.add(selector.clusterImageScanning(GitLabSecurityReportSummarySectionSelector::scannedResourcesCount));
        values.add(selector.containerScanning(GitLabSecurityReportSummarySectionSelector::scannedResourcesCount));
        values.add(selector.containerScanningForRegistry(
                GitLabSecurityReportSummarySectionSelector::scannedResourcesCount));
        values.add(selector.coverageFuzzing(GitLabSecurityReportSummarySectionSelector::scannedResourcesCount));
        values.add(selector.dast(GitLabSecurityReportSummarySectionSelector::scannedResourcesCount));
        values.add(selector.dependencyScanning(GitLabSecurityReportSummarySectionSelector::scannedResourcesCount));
        values.add(selector.generic(GitLabSecurityReportSummarySectionSelector::scannedResourcesCount));
        values.add(selector.sarif(GitLabSecurityReportSummarySectionSelector::scannedResourcesCount));
        values.add(selector.sast(GitLabSecurityReportSummarySectionSelector::scannedResourcesCount));
        values.add(selector.secretDetection(GitLabSecurityReportSummarySectionSelector::scannedResourcesCount));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecurityReportSummarySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecurityReportSummarySelectorImpl::new,
                GitLabSecurityReportSummarySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1);
    }
}
