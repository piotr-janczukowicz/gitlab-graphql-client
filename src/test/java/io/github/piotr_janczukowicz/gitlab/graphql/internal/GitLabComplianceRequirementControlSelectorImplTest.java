package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabControlExpressionSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabComplianceRequirementControlSelectorImplTest {

    private static final String RESPONSE = "{" + "\"controlExpressions\":[{\"id\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabComplianceRequirementControlSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.controlExpressions(GitLabControlExpressionSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabComplianceRequirementControlSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabComplianceRequirementControlSelectorImpl::new,
                GitLabComplianceRequirementControlSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"));
    }
}
