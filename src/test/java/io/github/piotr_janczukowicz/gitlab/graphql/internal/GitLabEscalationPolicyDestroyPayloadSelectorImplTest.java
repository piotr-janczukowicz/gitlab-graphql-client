package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEscalationPolicyTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabEscalationPolicyDestroyPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"escalationPolicy\":{\"description\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitLabEscalationPolicyDestroyPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.escalationPolicy(GitLabEscalationPolicyTypeSelector::description));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabEscalationPolicyDestroyPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabEscalationPolicyDestroyPayloadSelectorImpl::new,
                GitLabEscalationPolicyDestroyPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), "x");
    }
}
