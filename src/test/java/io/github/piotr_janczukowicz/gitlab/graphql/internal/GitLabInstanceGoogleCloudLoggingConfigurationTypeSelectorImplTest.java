package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabInstanceGoogleCloudLoggingConfigurationTypeSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"active\":true" + "," + "\"clientEmail\":\"x\"" + "," + "\"googleProjectIdName\":\"x\"" + ","
                    + "\"id\":\"x\"" + "," + "\"logIdName\":\"x\"" + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabInstanceGoogleCloudLoggingConfigurationTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.active());
        values.add(selector.clientEmail());
        values.add(selector.googleProjectIdName());
        values.add(selector.id());
        values.add(selector.logIdName());
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabInstanceGoogleCloudLoggingConfigurationTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabInstanceGoogleCloudLoggingConfigurationTypeSelectorImpl::new,
                GitLabInstanceGoogleCloudLoggingConfigurationTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", "x", "x", "x", "x");
    }
}
