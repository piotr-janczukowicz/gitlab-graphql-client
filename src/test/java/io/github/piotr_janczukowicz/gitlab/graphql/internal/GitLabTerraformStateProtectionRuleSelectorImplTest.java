package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformStateProtectionRuleAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformStateProtectionRuleAllowedFrom;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTerraformStateProtectionRuleSelectorImplTest {

    private static final String RESPONSE = "{" + "\"allowedFrom\":\"ANYWHERE\"" + "," + "\"id\":\"x\"" + ","
            + "\"minimumAccessLevelForWrite\":\"DEVELOPER\"" + "," + "\"stateName\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabTerraformStateProtectionRuleSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allowedFrom());
        values.add(selector.id());
        values.add(selector.minimumAccessLevelForWrite());
        values.add(selector.stateName());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTerraformStateProtectionRuleSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTerraformStateProtectionRuleSelectorImpl::new,
                GitLabTerraformStateProtectionRuleSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabTerraformStateProtectionRuleAllowedFrom.ANYWHERE,
                        "x",
                        GitLabTerraformStateProtectionRuleAccessLevel.DEVELOPER,
                        "x");
    }
}
