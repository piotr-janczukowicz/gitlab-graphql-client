package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGoogleCloudLoggingConfigurationTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabGoogleCloudLoggingConfigurationCreatePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"googleCloudLoggingConfiguration\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(
            final GitLabGoogleCloudLoggingConfigurationCreatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.googleCloudLoggingConfiguration(GitLabGoogleCloudLoggingConfigurationTypeSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGoogleCloudLoggingConfigurationCreatePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGoogleCloudLoggingConfigurationCreatePayloadSelectorImpl::new,
                GitLabGoogleCloudLoggingConfigurationCreatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), true);
    }
}
