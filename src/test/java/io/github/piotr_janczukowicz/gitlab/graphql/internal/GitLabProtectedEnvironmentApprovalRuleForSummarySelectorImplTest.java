package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentApprovalSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentApprovalSummaryStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProtectedEnvironmentApprovalRuleForSummarySelectorImplTest {

    private static final String RESPONSE = "{" + "\"accessLevel\":{\"humanAccess\": \"x\"}" + ","
            + "\"approvals\":[{\"comment\": \"x\"}]" + "," + "\"approvedCount\":1" + "," + "\"canApprove\":true" + ","
            + "\"group\":{\"achievementsPath\": \"x\"}" + "," + "\"pendingApprovalCount\":1" + ","
            + "\"requiredApprovals\":1" + "," + "\"status\":\"APPROVED\"" + "," + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(
            final GitLabProtectedEnvironmentApprovalRuleForSummarySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.accessLevel(GitLabAccessLevelSelector::humanAccess));
        values.add(selector.approvals(GitLabDeploymentApprovalSelector::comment));
        values.add(selector.approvedCount());
        values.add(selector.canApprove());
        values.add(selector.group(GitLabGroupSelector::achievementsPath));
        values.add(selector.pendingApprovalCount());
        values.add(selector.requiredApprovals());
        values.add(selector.status());
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProtectedEnvironmentApprovalRuleForSummarySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProtectedEnvironmentApprovalRuleForSummarySelectorImpl::new,
                GitLabProtectedEnvironmentApprovalRuleForSummarySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x", List.of("x"), 1, true, "x", 1, 1, GitLabDeploymentApprovalSummaryStatus.APPROVED, true);
    }
}
