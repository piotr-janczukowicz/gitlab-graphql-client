package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalProjectRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBranchProtectionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabExternalStatusCheckSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSquashOptionSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBranchRuleSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"approvalRules\":{\"nodes\": [{\"approvalsRequired\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"branchProtection\":{\"allowForcePush\": true}" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\""
            + ","
            + "\"externalStatusChecks\":{\"nodes\": [{\"externalUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"isDefault\":true" + "," + "\"isGroupLevel\":true" + ","
            + "\"isProtected\":true" + "," + "\"matchingBranchesCount\":1" + "," + "\"name\":\"x\"" + ","
            + "\"squashOption\":{\"helpText\": \"x\"}" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabBranchRuleSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.approvalRules(Paging.first(1), GitLabApprovalProjectRuleSelector::approvalsRequired));
        values.add(selector.branchProtection(GitLabBranchProtectionSelector::allowForcePush));
        values.add(selector.createdAt());
        values.add(selector.externalStatusChecks(Paging.first(1), GitLabExternalStatusCheckSelector::externalUrl));
        values.add(selector.id());
        values.add(selector.isDefault());
        values.add(selector.isGroupLevel());
        values.add(selector.isProtected());
        values.add(selector.matchingBranchesCount());
        values.add(selector.name());
        values.add(selector.squashOption(GitLabSquashOptionSelector::helpText));
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabBranchRuleSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabBranchRuleSelectorImpl::new, GitLabBranchRuleSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(1), false, null),
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        true,
                        true,
                        true,
                        1,
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
