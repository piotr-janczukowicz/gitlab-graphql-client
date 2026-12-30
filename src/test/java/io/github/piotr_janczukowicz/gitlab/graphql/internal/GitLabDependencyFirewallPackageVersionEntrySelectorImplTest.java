package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDependencyFirewallPackageVersionEntrySelectorImplTest {

    private static final String RESPONSE = "{" + "\"exceptions\":[\"x\"]" + "," + "\"name\":\"x\"" + ","
            + "\"reason\":\"x\"" + "," + "\"referenceLink\":\"x\"" + "," + "\"version\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabDependencyFirewallPackageVersionEntrySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.exceptions());
        values.add(selector.name());
        values.add(selector.reason());
        values.add(selector.referenceLink());
        values.add(selector.version());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDependencyFirewallPackageVersionEntrySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDependencyFirewallPackageVersionEntrySelectorImpl::new,
                GitLabDependencyFirewallPackageVersionEntrySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), "x", "x", "x", "x");
    }
}
