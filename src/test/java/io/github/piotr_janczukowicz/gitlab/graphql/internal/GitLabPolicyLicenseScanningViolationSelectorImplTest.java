package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPolicyLicenseScanningViolationSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"dependencies\":[\"x\"]" + "," + "\"license\":\"x\"" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabPolicyLicenseScanningViolationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.dependencies());
        values.add(selector.license());
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPolicyLicenseScanningViolationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPolicyLicenseScanningViolationSelectorImpl::new,
                GitLabPolicyLicenseScanningViolationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), "x", "x");
    }
}
