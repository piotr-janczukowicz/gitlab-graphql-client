package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementIntegrationType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementPayloadAlertFieldName;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementPayloadAlertFieldSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementPayloadAlertMappingFieldSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabAlertManagementHttpIntegrationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"active\":true" + "," + "\"apiUrl\":\"x\"" + "," + "\"id\":\"x\""
            + "," + "\"name\":\"x\"" + "," + "\"payloadAlertFields\":[{\"label\": \"x\"}]" + ","
            + "\"payloadAttributeMappings\":[{\"fieldName\": \"TITLE\"}]" + "," + "\"payloadExample\":\"x\"" + ","
            + "\"token\":\"x\"" + "," + "\"type\":\"PROMETHEUS\"" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAlertManagementHttpIntegrationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.active());
        values.add(selector.apiUrl());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.payloadAlertFields(GitLabAlertManagementPayloadAlertFieldSelector::label));
        values.add(selector.payloadAttributeMappings(GitLabAlertManagementPayloadAlertMappingFieldSelector::fieldName));
        values.add(selector.payloadExample());
        values.add(selector.token());
        values.add(selector.type());
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAlertManagementHttpIntegrationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAlertManagementHttpIntegrationSelectorImpl::new,
                GitLabAlertManagementHttpIntegrationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        "x",
                        "x",
                        "x",
                        List.of("x"),
                        List.of(GitLabAlertManagementPayloadAlertFieldName.TITLE),
                        "x",
                        "x",
                        GitLabAlertManagementIntegrationType.PROMETHEUS,
                        "x");
    }
}
