package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalReportType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyViolationErrorType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPolicyErrorSelectorImplTest {

    private static final String RESPONSE = "{" + "\"data\":\"text\"" + "," + "\"error\":\"SCAN_REMOVED\"" + ","
            + "\"message\":\"x\"" + "," + "\"reportType\":\"SCAN_FINDING\"" + "}";

    private static List<Object> readWithArguments(final GitLabPolicyErrorSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.data());
        values.add(selector.error());
        values.add(selector.message());
        values.add(selector.reportType());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPolicyErrorSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabPolicyErrorSelectorImpl::new, GitLabPolicyErrorSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabJson.of("text"),
                        GitLabPolicyViolationErrorType.SCAN_REMOVED,
                        "x",
                        GitLabApprovalReportType.SCAN_FINDING);
    }
}
