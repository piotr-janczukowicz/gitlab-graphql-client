package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScannedResourceSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityReportSummarySectionSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"scannedResources\":{\"nodes\": [{\"requestMethod\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"scannedResourcesCount\":1" + "," + "\"scannedResourcesCsvPath\":\"x\"" + ","
            + "\"scans\":{\"nodes\": [{\"errors\": [\"x\"]}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"vulnerabilitiesCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabSecurityReportSummarySectionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.scannedResources(Paging.first(1), GitLabScannedResourceSelector::requestMethod));
        values.add(selector.scannedResourcesCount());
        values.add(selector.scannedResourcesCsvPath());
        values.add(selector.scans(Paging.first(1), GitLabScanSelector::errors));
        values.add(selector.vulnerabilitiesCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecurityReportSummarySectionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecurityReportSummarySectionSelectorImpl::new,
                GitLabSecurityReportSummarySectionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null),
                        1,
                        "x",
                        new Connection<>(List.of(List.of("x")), false, null),
                        1);
    }
}
