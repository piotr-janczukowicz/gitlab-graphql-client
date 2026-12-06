package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformStateProtectionRuleAllowedFrom;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformStateProtectionRuleSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCreateTerraformStateProtectionRulePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"terraformStateProtectionRule\":{\"allowedFrom\": \"ANYWHERE\"}" + "}";

    private static List<Object> readWithArguments(
            final GitLabCreateTerraformStateProtectionRulePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.terraformStateProtectionRule(GitLabTerraformStateProtectionRuleSelector::allowedFrom));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCreateTerraformStateProtectionRulePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCreateTerraformStateProtectionRulePayloadSelectorImpl::new,
                GitLabCreateTerraformStateProtectionRulePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), GitLabTerraformStateProtectionRuleAllowedFrom.ANYWHERE);
    }
}
