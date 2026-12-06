package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkPolicySummarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceRequirementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineExecutionPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineExecutionSchedulePolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanExecutionPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanResultPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityManagementPolicySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabComplianceFrameworkSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"approvalPolicies\":{\"nodes\": [{\"csp\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"color\":\"x\"" + ","
            + "\"complianceRequirements\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"default\":true" + "," + "\"description\":\"x\"" + "," + "\"editPath\":\"x\"" + ","
            + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"namespace\":{\"achievementsPath\": \"x\"}" + ","
            + "\"namespaceId\":\"x\"" + "," + "\"pipelineConfigurationFullPath\":\"x\"" + ","
            + "\"pipelineExecutionPolicies\":{\"nodes\": [{\"csp\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"pipelineExecutionSchedulePolicies\":{\"nodes\": [{\"csp\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"projects\":{\"nodes\": [{\"actualRepositorySizeLimit\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"scanExecutionPolicies\":{\"nodes\": [{\"csp\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"scanResultPolicies\":{\"nodes\": [{\"csp\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"securityPolicies\":{\"nodes\": [{\"hasActiveProjects\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"vulnerabilityManagementPolicies\":{\"nodes\": [{\"csp\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabComplianceFrameworkSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.approvalPolicies(Paging.first(1), GitLabScanResultPolicySelector::csp));
        values.add(selector.color());
        values.add(selector.complianceRequirements(Paging.first(1), GitLabComplianceRequirementSelector::description));
        values.add(selector.isDefault());
        values.add(selector.description());
        values.add(selector.editPath());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.namespace(GitLabNamespaceSelector::achievementsPath));
        values.add(selector.namespaceId());
        values.add(selector.pipelineConfigurationFullPath());
        values.add(selector.pipelineExecutionPolicies(Paging.first(1), GitLabPipelineExecutionPolicySelector::csp));
        values.add(selector.pipelineExecutionSchedulePolicies(
                Paging.first(1), GitLabPipelineExecutionSchedulePolicySelector::csp));
        values.add(selector.projects(Paging.first(1), GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.scanExecutionPolicies(Paging.first(1), GitLabScanExecutionPolicySelector::csp));
        values.add(selector.scanResultPolicies(Paging.first(1), GitLabScanResultPolicySelector::csp));
        values.add(selector.securityPolicies(
                Paging.first(1), GitLabComplianceFrameworkPolicySummarySelector::hasActiveProjects));
        values.add(selector.updatedAt());
        values.add(selector.vulnerabilityManagementPolicies(
                Paging.first(1), GitLabVulnerabilityManagementPolicySelector::csp));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabComplianceFrameworkSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabComplianceFrameworkSelectorImpl::new,
                GitLabComplianceFrameworkSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(true), false, null),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        true,
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        new Connection<>(List.of(true), false, null));
    }
}
