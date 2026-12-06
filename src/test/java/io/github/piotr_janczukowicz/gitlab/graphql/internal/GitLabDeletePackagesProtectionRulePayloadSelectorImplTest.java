package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesProtectionRuleSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDeletePackagesProtectionRulePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"packageProtectionRule\":{\"id\": \"x\"}" + "}";

    private static List<Object> readWithArguments(
            final GitLabDeletePackagesProtectionRulePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.packageProtectionRule(GitLabPackagesProtectionRuleSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDeletePackagesProtectionRulePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDeletePackagesProtectionRulePayloadSelectorImpl::new,
                GitLabDeletePackagesProtectionRulePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), "x");
    }
}
