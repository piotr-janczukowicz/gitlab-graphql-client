package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabLicensedFeatureAvailabilitySelectorImplTest {

    private static final String RESPONSE = "{" + "\"available\":true" + "," + "\"requiredPlan\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabLicensedFeatureAvailabilitySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.available());
        values.add(selector.requiredPlan());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabLicensedFeatureAvailabilitySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabLicensedFeatureAvailabilitySelectorImpl::new,
                GitLabLicensedFeatureAvailabilitySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x");
    }
}
