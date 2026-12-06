package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAssetTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSecurityReportFindingPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSeverityOverrideSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDetailBaseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDismissalReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityEvidenceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityFindingTokenStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityIdentifierSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityIssueLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityLocationClusterImageScanningSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityRemediationTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityReportType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityScannerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverity;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityValidityDisplayState;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPipelineSecurityReportFindingSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"aiResolutionAvailable\":true" + "," + "\"aiResolutionEnabled\":true"
            + "," + "\"assets\":[{\"name\": \"x\"}]" + "," + "\"description\":\"x\"" + "," + "\"descriptionHtml\":\"x\""
            + "," + "\"details\":[{\"__typename\": \"VulnerabilityDetailBase\", \"description\": \"x\"}]" + ","
            + "\"dismissalReason\":\"ACCEPTABLE_RISK\"" + "," + "\"dismissedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"dismissedBy\":{\"active\": true}" + "," + "\"evidence\":{\"summary\": \"x\"}" + ","
            + "\"falsePositive\":true" + "," + "\"findingTokenStatus\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"identifiers\":[{\"externalId\": \"x\"}]" + ","
            + "\"issueLinks\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"links\":[{\"name\": \"x\"}]" + ","
            + "\"location\":{\"__typename\": \"VulnerabilityLocationClusterImageScanning\", \"image\": \"x\"}" + ","
            + "\"mergeRequest\":{\"allowCollaboration\": true}" + "," + "\"originalSeverity\":\"INFO\"" + ","
            + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"remediations\":[{\"diff\": \"x\"}]" + ","
            + "\"reportType\":\"SAST\"" + "," + "\"scanner\":{\"externalId\": \"x\"}" + "," + "\"severity\":\"INFO\""
            + ","
            + "\"severityOverrides\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"solution\":\"x\"" + "," + "\"solutionHtml\":\"x\"" + "," + "\"state\":\"CONFIRMED\"" + ","
            + "\"stateComment\":\"x\"" + "," + "\"title\":\"x\"" + "," + "\"unverified\":true" + ","
            + "\"userPermissions\":{\"adminVulnerability\": true}" + "," + "\"uuid\":\"x\"" + ","
            + "\"validityDisplayState\":\"ACTIVE\"" + "," + "\"vulnerability\":{\"aiExplanationAvailable\": true}"
            + "}";

    private static List<Object> readWithArguments(final GitLabPipelineSecurityReportFindingSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.aiResolutionAvailable());
        values.add(selector.aiResolutionEnabled());
        values.add(selector.assets(GitLabAssetTypeSelector::name));
        values.add(selector.description());
        values.add(selector.descriptionHtml());
        values.add(selector.details(child -> child.on(
                GitLabVulnerabilityDetailBaseSelector.class, GitLabVulnerabilityDetailBaseSelector::description)));
        values.add(selector.dismissalReason());
        values.add(selector.dismissedAt());
        values.add(selector.dismissedBy(GitLabUserCoreSelector::active));
        values.add(selector.evidence(GitLabVulnerabilityEvidenceSelector::summary));
        values.add(selector.falsePositive());
        values.add(selector.findingTokenStatus(GitLabVulnerabilityFindingTokenStatusSelector::createdAt));
        values.add(selector.identifiers(GitLabVulnerabilityIdentifierSelector::externalId));
        values.add(selector.issueLinks(Paging.first(1), GitLabVulnerabilityIssueLinkSelector::id));
        values.add(selector.links(GitLabVulnerabilityLinkSelector::name));
        values.add(selector.location(child -> child.on(
                GitLabVulnerabilityLocationClusterImageScanningSelector.class,
                GitLabVulnerabilityLocationClusterImageScanningSelector::image)));
        values.add(selector.mergeRequest(GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.originalSeverity());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.remediations(GitLabVulnerabilityRemediationTypeSelector::diff));
        values.add(selector.reportType());
        values.add(selector.scanner(GitLabVulnerabilityScannerSelector::externalId));
        values.add(selector.severity());
        values.add(selector.severityOverrides(Paging.first(1), GitLabSeverityOverrideSelector::createdAt));
        values.add(selector.solution());
        values.add(selector.solutionHtml());
        values.add(selector.state());
        values.add(selector.stateComment());
        values.add(selector.title());
        values.add(selector.unverified());
        values.add(
                selector.userPermissions(GitLabPipelineSecurityReportFindingPermissionsSelector::adminVulnerability));
        values.add(selector.uuid());
        values.add(selector.validityDisplayState());
        values.add(selector.vulnerability(GitLabVulnerabilitySelector::aiExplanationAvailable));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPipelineSecurityReportFindingSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPipelineSecurityReportFindingSelectorImpl::new,
                GitLabPipelineSecurityReportFindingSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        true,
                        List.of("x"),
                        "x",
                        "x",
                        List.of("x"),
                        GitLabVulnerabilityDismissalReason.ACCEPTABLE_RISK,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        "x",
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        List.of("x"),
                        new Connection<>(List.of("x"), false, null),
                        List.of("x"),
                        "x",
                        true,
                        GitLabVulnerabilitySeverity.INFO,
                        1.5,
                        List.of("x"),
                        GitLabVulnerabilityReportType.SAST,
                        "x",
                        GitLabVulnerabilitySeverity.INFO,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        "x",
                        GitLabVulnerabilityState.CONFIRMED,
                        "x",
                        "x",
                        true,
                        true,
                        "x",
                        GitLabVulnerabilityValidityDisplayState.ACTIVE,
                        true);
    }
}
