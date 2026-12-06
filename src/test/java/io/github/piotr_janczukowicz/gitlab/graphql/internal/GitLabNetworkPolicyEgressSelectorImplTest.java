package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabNetworkPolicyEgressSelectorImplTest {

    private static final String RESPONSE = "{" + "\"allow\":\"x\"" + "," + "\"except\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabNetworkPolicyEgressSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allow());
        values.add(selector.except());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabNetworkPolicyEgressSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabNetworkPolicyEgressSelectorImpl::new,
                GitLabNetworkPolicyEgressSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"));
    }
}
