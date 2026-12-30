package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallPackageVersionEntrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallRuleLastModifiedSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallRuleType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecurityPolicySourceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyEnforcementType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyScopeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicyRelationType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDependencyFirewallRuleActivitySelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"activityCount\":1" + "," + "\"allowedPackageVersionEntries\":[{\"exceptions\": [\"x\"]}]" + ","
                    + "\"blockedCount\":1" + "," + "\"enabled\":true" + "," + "\"id\":\"x\"" + ","
                    + "\"lastModified\":{\"at\": \"2024-05-01T10:15:30Z\"}" + "," + "\"mode\":\"ENFORCE\"" + ","
                    + "\"packageVersionEntries\":[{\"exceptions\": [\"x\"]}]" + "," + "\"policyName\":\"x\"" + ","
                    + "\"ruleType\":\"LICENSE\"" + "," + "\"scope\":{\"excludingArchivedProjects\": true}" + ","
                    + "\"source\":{\"__typename\": \"GroupSecurityPolicySource\", \"inherited\": true}" + ","
                    + "\"sourceRelationship\":\"DIRECT\"" + "," + "\"warnedCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabDependencyFirewallRuleActivitySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.activityCount());
        values.add(
                selector.allowedPackageVersionEntries(GitLabDependencyFirewallPackageVersionEntrySelector::exceptions));
        values.add(selector.blockedCount());
        values.add(selector.enabled());
        values.add(selector.id());
        values.add(selector.lastModified(GitLabDependencyFirewallRuleLastModifiedSelector::at));
        values.add(selector.mode());
        values.add(selector.packageVersionEntries(GitLabDependencyFirewallPackageVersionEntrySelector::exceptions));
        values.add(selector.policyName());
        values.add(selector.ruleType());
        values.add(selector.scope(GitLabPolicyScopeSelector::excludingArchivedProjects));
        values.add(selector.source(child -> child.on(
                GitLabGroupSecurityPolicySourceSelector.class, GitLabGroupSecurityPolicySourceSelector::inherited)));
        values.add(selector.sourceRelationship());
        values.add(selector.warnedCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDependencyFirewallRuleActivitySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDependencyFirewallRuleActivitySelectorImpl::new,
                GitLabDependencyFirewallRuleActivitySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1,
                        List.of(List.of("x")),
                        1,
                        true,
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitLabPolicyEnforcementType.ENFORCE,
                        List.of(List.of("x")),
                        "x",
                        GitLabDependencyFirewallRuleType.LICENSE,
                        true,
                        true,
                        GitLabSecurityPolicyRelationType.DIRECT,
                        1);
    }
}
