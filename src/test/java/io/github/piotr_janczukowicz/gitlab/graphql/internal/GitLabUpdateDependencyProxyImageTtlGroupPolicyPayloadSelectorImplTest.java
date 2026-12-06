package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyProxyImageTtlGroupPolicySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUpdateDependencyProxyImageTtlGroupPolicyPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + ","
            + "\"dependencyProxyImageTtlPolicy\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"errors\":[\"x\"]"
            + "}";

    private static List<Object> readWithArguments(
            final GitLabUpdateDependencyProxyImageTtlGroupPolicyPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.dependencyProxyImageTtlPolicy(GitLabDependencyProxyImageTtlGroupPolicySelector::createdAt));
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUpdateDependencyProxyImageTtlGroupPolicyPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabUpdateDependencyProxyImageTtlGroupPolicyPayloadSelectorImpl::new,
                GitLabUpdateDependencyProxyImageTtlGroupPolicyPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", Instant.parse("2024-05-01T10:15:30Z"), List.of("x"));
    }
}
