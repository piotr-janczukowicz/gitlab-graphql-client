package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalReportType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyAnyMergeRequestViolationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyComparisonPipelineSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyErrorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyLicenseScanningViolationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyScanFindingViolationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyViolationInfoSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPolicyViolationDetailsSelectorImplTest {

    private static final String TEXT = "text";

    private static final String RESPONSE = "{" + "\"anyMergeRequest\":[{\"commits\": \"text\"}]" + ","
            + "\"comparisonPipelines\":[{\"reportType\": \"SCAN_FINDING\"}]" + "," + "\"errors\":[{\"data\": \"text\"}]"
            + "," + "\"licenseScanning\":[{\"dependencies\": [\"x\"]}]" + ","
            + "\"newScanFinding\":[{\"location\": \"text\"}]" + "," + "\"policies\":[{\"dismissed\": true}]" + ","
            + "\"previousScanFinding\":[{\"location\": \"text\"}]" + "," + "\"violationsCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabPolicyViolationDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.anyMergeRequest(GitLabPolicyAnyMergeRequestViolationSelector::commits));
        values.add(selector.comparisonPipelines(GitLabPolicyComparisonPipelineSelector::reportType));
        values.add(selector.errors(GitLabPolicyErrorSelector::data));
        values.add(selector.licenseScanning(GitLabPolicyLicenseScanningViolationSelector::dependencies));
        values.add(selector.newScanFinding(GitLabPolicyScanFindingViolationSelector::location));
        values.add(selector.policies(GitLabPolicyViolationInfoSelector::dismissed));
        values.add(selector.previousScanFinding(GitLabPolicyScanFindingViolationSelector::location));
        values.add(selector.violationsCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPolicyViolationDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPolicyViolationDetailsSelectorImpl::new,
                GitLabPolicyViolationDetailsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of(GitLabJson.of(TEXT)),
                        List.of(GitLabApprovalReportType.SCAN_FINDING),
                        List.of(GitLabJson.of(TEXT)),
                        List.of(List.of("x")),
                        List.of(GitLabJson.of(TEXT)),
                        List.of(true),
                        List.of(GitLabJson.of(TEXT)),
                        1);
    }
}
