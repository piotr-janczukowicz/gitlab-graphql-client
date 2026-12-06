package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnthropicComplianceIntegrationDisabledReason;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAnthropicComplianceIntegrationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"disabledReason\":\"INVALID_KEY\"" + "," + "\"enabled\":true" + ","
            + "\"lastSuccessfulSyncAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\""
            + "}";

    private static List<Object> readWithArguments(final GitLabAnthropicComplianceIntegrationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.disabledReason());
        values.add(selector.enabled());
        values.add(selector.lastSuccessfulSyncAt());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAnthropicComplianceIntegrationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAnthropicComplianceIntegrationSelectorImpl::new,
                GitLabAnthropicComplianceIntegrationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabAnthropicComplianceIntegrationDisabledReason.INVALID_KEY,
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
