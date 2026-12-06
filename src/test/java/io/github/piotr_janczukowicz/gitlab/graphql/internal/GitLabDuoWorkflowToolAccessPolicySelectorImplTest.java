package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowFirstPartyToolPermissionSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoWorkflowToolAccessPolicySelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"allow\":[\"x\"]" + "," + "\"ask\":[\"x\"]" + "," + "\"ceiling\":true" + "," + "\"deny\":[\"x\"]"
                    + "," + "\"firstPartyTools\":[{\"name\": \"x\"}]" + "," + "\"promote\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabDuoWorkflowToolAccessPolicySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allow());
        values.add(selector.ask());
        values.add(selector.ceiling());
        values.add(selector.deny());
        values.add(selector.firstPartyTools(GitLabDuoWorkflowFirstPartyToolPermissionSelector::name));
        values.add(selector.promote());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoWorkflowToolAccessPolicySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoWorkflowToolAccessPolicySelectorImpl::new,
                GitLabDuoWorkflowToolAccessPolicySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), List.of("x"), true, List.of("x"), List.of("x"), List.of("x"));
    }
}
