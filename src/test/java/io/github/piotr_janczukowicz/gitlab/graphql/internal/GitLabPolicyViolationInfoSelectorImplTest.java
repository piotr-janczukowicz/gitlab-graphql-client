package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalReportType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyEnforcementType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyViolationStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPolicyViolationInfoSelectorImplTest {

    private static final String RESPONSE = "{" + "\"dismissed\":true" + "," + "\"enforcementType\":\"ENFORCE\"" + ","
            + "\"name\":\"x\"" + "," + "\"reportType\":\"SCAN_FINDING\"" + "," + "\"securityPolicyId\":\"x\"" + ","
            + "\"status\":\"FAILED\"" + "}";

    private static List<Object> readWithArguments(final GitLabPolicyViolationInfoSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.dismissed());
        values.add(selector.enforcementType());
        values.add(selector.name());
        values.add(selector.reportType());
        values.add(selector.securityPolicyId());
        values.add(selector.status());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPolicyViolationInfoSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPolicyViolationInfoSelectorImpl::new,
                GitLabPolicyViolationInfoSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        GitLabPolicyEnforcementType.ENFORCE,
                        "x",
                        GitLabApprovalReportType.SCAN_FINDING,
                        "x",
                        GitLabPolicyViolationStatus.FAILED);
    }
}
