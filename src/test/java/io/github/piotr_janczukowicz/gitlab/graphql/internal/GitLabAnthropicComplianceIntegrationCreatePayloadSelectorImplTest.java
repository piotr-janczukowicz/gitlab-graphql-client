package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnthropicComplianceIntegrationDisabledReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnthropicComplianceIntegrationErrorReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnthropicComplianceIntegrationSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAnthropicComplianceIntegrationCreatePayloadSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"anthropicComplianceIntegration\":{\"disabledReason\": \"INVALID_KEY\"}" + ","
            + "\"clientMutationId\":\"x\"" + "," + "\"errorReason\":\"INVALID_KEY\"" + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(
            final GitLabAnthropicComplianceIntegrationCreatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(
                selector.anthropicComplianceIntegration(GitLabAnthropicComplianceIntegrationSelector::disabledReason));
        values.add(selector.clientMutationId());
        values.add(selector.errorReason());
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAnthropicComplianceIntegrationCreatePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAnthropicComplianceIntegrationCreatePayloadSelectorImpl::new,
                GitLabAnthropicComplianceIntegrationCreatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabAnthropicComplianceIntegrationDisabledReason.INVALID_KEY,
                        "x",
                        GitLabAnthropicComplianceIntegrationErrorReason.INVALID_KEY,
                        List.of("x"));
    }
}
