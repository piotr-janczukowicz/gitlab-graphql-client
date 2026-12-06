package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceGoogleCloudLoggingConfigurationTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabInstanceGoogleCloudLoggingConfigurationUpdatePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"instanceGoogleCloudLoggingConfiguration\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(
            final GitLabInstanceGoogleCloudLoggingConfigurationUpdatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.instanceGoogleCloudLoggingConfiguration(
                GitLabInstanceGoogleCloudLoggingConfigurationTypeSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabInstanceGoogleCloudLoggingConfigurationUpdatePayloadSelectorImpl selector =
                SelectorReads.readMapped(
                        RESPONSE,
                        GitLabInstanceGoogleCloudLoggingConfigurationUpdatePayloadSelectorImpl::new,
                        GitLabInstanceGoogleCloudLoggingConfigurationUpdatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), true);
    }
}
