package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicyValidationErrorSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabScanExecutionPolicyCommitPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"branch\":\"x\"" + "," + "\"clientMutationId\":\"x\"" + ","
            + "\"errors\":[\"x\"]" + "," + "\"validationErrors\":[{\"field\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabScanExecutionPolicyCommitPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.branch());
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.validationErrors(GitLabSecurityPolicyValidationErrorSelector::field));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabScanExecutionPolicyCommitPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabScanExecutionPolicyCommitPayloadSelectorImpl::new,
                GitLabScanExecutionPolicyCommitPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", List.of("x"), List.of("x"));
    }
}
