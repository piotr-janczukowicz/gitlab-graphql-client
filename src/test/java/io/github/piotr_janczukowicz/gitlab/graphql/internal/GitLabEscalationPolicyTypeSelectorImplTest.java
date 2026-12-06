package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEscalationRuleTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabEscalationPolicyTypeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"description\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\""
            + "," + "\"rules\":[{\"elapsedTimeSeconds\": 1}]" + "}";

    private static List<Object> readWithArguments(final GitLabEscalationPolicyTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.description());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.rules(GitLabEscalationRuleTypeSelector::elapsedTimeSeconds));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabEscalationPolicyTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabEscalationPolicyTypeSelectorImpl::new,
                GitLabEscalationPolicyTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", List.of(1));
    }
}
