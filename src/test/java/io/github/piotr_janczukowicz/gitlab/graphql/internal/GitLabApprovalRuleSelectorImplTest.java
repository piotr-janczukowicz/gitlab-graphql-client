package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalRuleBlockageReasonSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalRuleType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalScanResultPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabApprovalRuleSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"allowMergeWhenInvalid\":true" + "," + "\"approvalsRequired\":1" + "," + "\"approved\":true" + ","
                    + "\"approvedBy\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"blockageReason\":{\"baseCoverage\": 1.5}" + ","
                    + "\"commentedBy\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"containsHiddenGroups\":true" + "," + "\"eligibleApprovers\":[{\"active\": true}]" + ","
                    + "\"groups\":{\"nodes\": [{\"achievementsPath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"id\":\"x\"" + "," + "\"invalid\":true" + "," + "\"name\":\"x\"" + ","
                    + "\"overridden\":true" + "," + "\"patterns\":[\"x\"]" + ","
                    + "\"scanResultPolicies\":[{\"approvalsRequired\": 1}]" + "," + "\"section\":\"x\"" + ","
                    + "\"sourceRule\":{\"allowMergeWhenInvalid\": true}" + "," + "\"type\":\"REGULAR\"" + ","
                    + "\"users\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "}";

    private static List<Object> readWithArguments(final GitLabApprovalRuleSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allowMergeWhenInvalid());
        values.add(selector.approvalsRequired());
        values.add(selector.approved());
        values.add(selector.approvedBy(Paging.first(1), GitLabUserCoreSelector::active));
        values.add(selector.blockageReason(GitLabApprovalRuleBlockageReasonSelector::baseCoverage));
        values.add(selector.commentedBy(Paging.first(1), GitLabUserCoreSelector::active));
        values.add(selector.containsHiddenGroups());
        values.add(selector.eligibleApprovers(GitLabUserCoreSelector::active));
        values.add(selector.groups(Paging.first(1), GitLabGroupSelector::achievementsPath));
        values.add(selector.id());
        values.add(selector.invalid());
        values.add(selector.name());
        values.add(selector.overridden());
        values.add(selector.patterns());
        values.add(selector.scanResultPolicies(GitLabApprovalScanResultPolicySelector::approvalsRequired));
        values.add(selector.section());
        values.add(selector.sourceRule(GitLabApprovalRuleSelector::allowMergeWhenInvalid));
        values.add(selector.type());
        values.add(selector.users(Paging.first(1), GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabApprovalRuleSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabApprovalRuleSelectorImpl::new, GitLabApprovalRuleSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        1,
                        true,
                        new Connection<>(List.of(true), false, null),
                        1.5,
                        new Connection<>(List.of(true), false, null),
                        true,
                        List.of(true),
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        true,
                        "x",
                        true,
                        List.of("x"),
                        List.of(1),
                        "x",
                        true,
                        GitLabApprovalRuleType.REGULAR,
                        new Connection<>(List.of(true), false, null));
    }
}
