package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalPolicyAttributesTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyScheduleTestRunSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyScopeSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityPolicyTypeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"csp\":true" + "," + "\"description\":\"x\"" + ","
            + "\"editPath\":\"x\"" + "," + "\"enabled\":true" + "," + "\"id\":\"x\"" + "," + "\"linkedProjectsCount\":1"
            + "," + "\"name\":\"x\"" + ","
            + "\"policyAttributes\":{\"__typename\": \"ApprovalPolicyAttributesType\", \"deprecatedProperties\": [\"x\"]}"
            + "," + "\"policyConfigurationId\":\"x\"" + "," + "\"policyScope\":{\"excludingArchivedProjects\": true}"
            + ","
            + "\"testRuns\":{\"nodes\": [{\"completed\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"type\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"yaml\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabSecurityPolicyTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.csp());
        values.add(selector.description());
        values.add(selector.editPath());
        values.add(selector.enabled());
        values.add(selector.id());
        values.add(selector.linkedProjectsCount());
        values.add(selector.name());
        values.add(selector.policyAttributes(child -> child.on(
                GitLabApprovalPolicyAttributesTypeSelector.class,
                GitLabApprovalPolicyAttributesTypeSelector::deprecatedProperties)));
        values.add(selector.policyConfigurationId());
        values.add(selector.policyScope(GitLabPolicyScopeSelector::excludingArchivedProjects));
        values.add(selector.testRuns(Paging.first(1), GitLabPolicyScheduleTestRunSelector::completed));
        values.add(selector.type());
        values.add(selector.updatedAt());
        values.add(selector.yaml());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecurityPolicyTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecurityPolicyTypeSelectorImpl::new,
                GitLabSecurityPolicyTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        "x",
                        "x",
                        true,
                        "x",
                        1,
                        "x",
                        List.of("x"),
                        "x",
                        true,
                        new Connection<>(List.of(true), false, null),
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x");
    }
}
