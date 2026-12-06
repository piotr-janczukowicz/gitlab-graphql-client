package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalProjectRuleSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBranchRuleApprovalProjectRuleCreatePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"approvalRule\":{\"approvalsRequired\": 1}" + ","
            + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(
            final GitLabBranchRuleApprovalProjectRuleCreatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.approvalRule(GitLabApprovalProjectRuleSelector::approvalsRequired));
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabBranchRuleApprovalProjectRuleCreatePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabBranchRuleApprovalProjectRuleCreatePayloadSelectorImpl::new,
                GitLabBranchRuleApprovalProjectRuleCreatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, "x", List.of("x"));
    }
}
