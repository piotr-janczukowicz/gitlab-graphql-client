package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalRuleType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabApprovalProjectRuleSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"approvalsRequired\":1" + "," + "\"coverageMinimumThreshold\":1.5" + ","
                    + "\"eligibleApprovers\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"type\":\"REGULAR\"" + "}";

    private static List<Object> readWithArguments(final GitLabApprovalProjectRuleSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.approvalsRequired());
        values.add(selector.coverageMinimumThreshold());
        values.add(selector.eligibleApprovers(Paging.first(1), GitLabUserCoreSelector::active));
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabApprovalProjectRuleSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabApprovalProjectRuleSelectorImpl::new,
                GitLabApprovalProjectRuleSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1, 1.5, new Connection<>(List.of(true), false, null), "x", "x", GitLabApprovalRuleType.REGULAR);
    }
}
