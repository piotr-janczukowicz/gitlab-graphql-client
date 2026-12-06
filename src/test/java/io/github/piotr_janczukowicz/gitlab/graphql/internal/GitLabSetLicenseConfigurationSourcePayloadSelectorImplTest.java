package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPreferredLicenseSourceConfiguration;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSetLicenseConfigurationSourcePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"licenseConfigurationSource\":\"SBOM\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabSetLicenseConfigurationSourcePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.licenseConfigurationSource());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSetLicenseConfigurationSourcePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSetLicenseConfigurationSourcePayloadSelectorImpl::new,
                GitLabSetLicenseConfigurationSourcePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), GitLabSecurityPreferredLicenseSourceConfiguration.SBOM);
    }
}
