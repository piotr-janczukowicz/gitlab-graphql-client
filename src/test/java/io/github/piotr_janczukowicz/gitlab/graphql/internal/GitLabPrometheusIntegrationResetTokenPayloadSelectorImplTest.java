package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementPrometheusIntegrationSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabPrometheusIntegrationResetTokenPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"integration\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(
            final GitLabPrometheusIntegrationResetTokenPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.integration(GitLabAlertManagementPrometheusIntegrationSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPrometheusIntegrationResetTokenPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPrometheusIntegrationResetTokenPayloadSelectorImpl::new,
                GitLabPrometheusIntegrationResetTokenPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), true);
    }
}
