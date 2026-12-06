package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPipelineSecurityReportFindingPermissionsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"adminVulnerability\":true" + "," + "\"confirmVulnerability\":true" + "," + "\"createIssue\":true"
                    + "," + "\"dismissVulnerability\":true" + "," + "\"resolveVulnerability\":true" + ","
                    + "\"revertVulnerability\":true" + "," + "\"updateVulnerabilitySeverity\":true" + "}";

    private static List<Object> readWithArguments(
            final GitLabPipelineSecurityReportFindingPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.adminVulnerability());
        values.add(selector.confirmVulnerability());
        values.add(selector.createIssue());
        values.add(selector.dismissVulnerability());
        values.add(selector.resolveVulnerability());
        values.add(selector.revertVulnerability());
        values.add(selector.updateVulnerabilitySeverity());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPipelineSecurityReportFindingPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPipelineSecurityReportFindingPermissionsSelectorImpl::new,
                GitLabPipelineSecurityReportFindingPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true, true, true, true, true);
    }
}
