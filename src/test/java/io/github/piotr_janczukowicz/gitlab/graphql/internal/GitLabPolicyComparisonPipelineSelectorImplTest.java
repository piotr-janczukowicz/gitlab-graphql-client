package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalReportType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPolicyComparisonPipelineSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"reportType\":\"SCAN_FINDING\"" + "," + "\"source\":[\"x\"]" + "," + "\"target\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabPolicyComparisonPipelineSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.reportType());
        values.add(selector.source());
        values.add(selector.target());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPolicyComparisonPipelineSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPolicyComparisonPipelineSelectorImpl::new,
                GitLabPolicyComparisonPipelineSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabApprovalReportType.SCAN_FINDING, List.of("x"), List.of("x"));
    }
}
