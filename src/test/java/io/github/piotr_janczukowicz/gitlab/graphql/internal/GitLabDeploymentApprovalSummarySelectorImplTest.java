package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentApprovalSummaryStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProtectedEnvironmentApprovalRuleForSummarySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDeploymentApprovalSummarySelectorImplTest {

    private static final String RESPONSE = "{" + "\"rules\":[{\"approvedCount\": 1}]" + "," + "\"status\":\"APPROVED\""
            + "," + "\"totalPendingApprovalCount\":1" + "," + "\"totalRequiredApprovals\":1" + "}";

    private static List<Object> readWithArguments(final GitLabDeploymentApprovalSummarySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.rules(GitLabProtectedEnvironmentApprovalRuleForSummarySelector::approvedCount));
        values.add(selector.status());
        values.add(selector.totalPendingApprovalCount());
        values.add(selector.totalRequiredApprovals());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDeploymentApprovalSummarySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDeploymentApprovalSummarySelectorImpl::new,
                GitLabDeploymentApprovalSummarySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(1), GitLabDeploymentApprovalSummaryStatus.APPROVED, 1, 1);
    }
}
