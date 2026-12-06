package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecurityPolicySourceSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabComplianceFrameworkPolicySummarySelectorImplTest {

    private static final String RESPONSE = "{" + "\"hasActiveProjects\":true" + "," + "\"name\":\"x\"" + ","
            + "\"source\":{\"__typename\": \"GroupSecurityPolicySource\", \"inherited\": true}" + "," + "\"type\":\"x\""
            + "}";

    private static List<Object> readWithArguments(final GitLabComplianceFrameworkPolicySummarySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.hasActiveProjects());
        values.add(selector.name());
        values.add(selector.source(child -> child.on(
                GitLabGroupSecurityPolicySourceSelector.class, GitLabGroupSecurityPolicySourceSelector::inherited)));
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabComplianceFrameworkPolicySummarySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabComplianceFrameworkPolicySummarySelectorImpl::new,
                GitLabComplianceFrameworkPolicySummarySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", true, "x");
    }
}
