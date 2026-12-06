package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalRuleBlockageReasonKind;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabApprovalRuleBlockageReasonSelectorImplTest {

    private static final String RESPONSE = "{" + "\"baseCoverage\":1.5" + "," + "\"coverage\":1.5" + ","
            + "\"reason\":\"BELOW_THRESHOLD\"" + "," + "\"threshold\":1.5" + "}";

    private static List<Object> readWithArguments(final GitLabApprovalRuleBlockageReasonSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.baseCoverage());
        values.add(selector.coverage());
        values.add(selector.reason());
        values.add(selector.threshold());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabApprovalRuleBlockageReasonSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabApprovalRuleBlockageReasonSelectorImpl::new,
                GitLabApprovalRuleBlockageReasonSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, 1.5, GitLabApprovalRuleBlockageReasonKind.BELOW_THRESHOLD, 1.5);
    }
}
