package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementIntegrationType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabAlertManagementPrometheusIntegrationSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"active\":true" + "," + "\"apiUrl\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + ","
                    + "\"token\":\"x\"" + "," + "\"type\":\"PROMETHEUS\"" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabAlertManagementPrometheusIntegrationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.active());
        values.add(selector.apiUrl());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.token());
        values.add(selector.type());
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAlertManagementPrometheusIntegrationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAlertManagementPrometheusIntegrationSelectorImpl::new,
                GitLabAlertManagementPrometheusIntegrationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(true, "x", "x", "x", "x", GitLabAlertManagementIntegrationType.PROMETHEUS, "x");
    }
}
