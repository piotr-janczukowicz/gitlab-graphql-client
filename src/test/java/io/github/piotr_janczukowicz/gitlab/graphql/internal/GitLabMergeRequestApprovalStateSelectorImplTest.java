package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestApprovalStateSelectorImplTest {

    private static final String RESPONSE = "{" + "\"approvalRulesOverwritten\":true" + ","
            + "\"invalidApproversRules\":[{\"allowMergeWhenInvalid\": true}]" + ","
            + "\"rules\":[{\"allowMergeWhenInvalid\": true}]" + ","
            + "\"suggestedApprovers\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabMergeRequestApprovalStateSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.approvalRulesOverwritten());
        values.add(selector.invalidApproversRules(GitLabApprovalRuleSelector::allowMergeWhenInvalid));
        values.add(selector.rules(GitLabApprovalRuleSelector::allowMergeWhenInvalid));
        values.add(selector.suggestedApprovers(Paging.first(1), GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMergeRequestApprovalStateSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestApprovalStateSelectorImpl::new,
                GitLabMergeRequestApprovalStateSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(true, List.of(true), List.of(true), new Connection<>(List.of(true), false, null));
    }
}
