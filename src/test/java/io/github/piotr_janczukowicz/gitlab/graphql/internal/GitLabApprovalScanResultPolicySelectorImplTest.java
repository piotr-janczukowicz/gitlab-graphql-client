package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalReportType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabApprovalScanResultPolicySelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"approvalsRequired\":1" + "," + "\"name\":\"x\"" + "," + "\"reportType\":\"SCAN_FINDING\"" + "}";

    private static List<Object> readWithArguments(final GitLabApprovalScanResultPolicySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.approvalsRequired());
        values.add(selector.name());
        values.add(selector.reportType());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabApprovalScanResultPolicySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabApprovalScanResultPolicySelectorImpl::new,
                GitLabApprovalScanResultPolicySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, "x", GitLabApprovalReportType.SCAN_FINDING);
    }
}
