package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanFeatureSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabSecurityConfigurationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"autoDevopsEnabled\":true" + "," + "\"autoDevopsHelpPagePath\":\"x\""
            + "," + "\"autoDevopsPath\":\"x\"" + "," + "\"canApplyProfiles\":true" + ","
            + "\"canEnableAutoDevops\":true" + "," + "\"canEnableSpp\":true" + "," + "\"canManageAttributes\":true"
            + "," + "\"canReadAttributes\":true" + "," + "\"containerScanningForRegistryEnabled\":true" + ","
            + "\"features\":[{\"available\": true}]" + "," + "\"gitlabCiHistoryPath\":\"x\"" + ","
            + "\"gitlabCiPresent\":true" + "," + "\"groupFullPath\":\"x\"" + "," + "\"groupManageAttributesPath\":\"x\""
            + "," + "\"helpPagePath\":\"x\"" + "," + "\"isGitlabCom\":true" + "," + "\"latestPipelinePath\":\"x\"" + ","
            + "\"licenseConfigurationSource\":\"x\"" + "," + "\"licenseScanningForCyclonedxEnabled\":true" + ","
            + "\"maxTrackedRefs\":1" + "," + "\"secretDetectionConfigurationPath\":\"x\"" + ","
            + "\"secretPushProtectionAvailable\":true" + "," + "\"secretPushProtectionEnabled\":true" + ","
            + "\"secretPushProtectionEnforced\":true" + "," + "\"secretPushProtectionLicensed\":true" + ","
            + "\"securityScanProfilesLicensed\":true" + "," + "\"securityTrainingEnabled\":true" + ","
            + "\"upgradePath\":\"x\"" + "," + "\"userIsProjectAdmin\":true" + "," + "\"validityChecksAvailable\":true"
            + "," + "\"validityChecksEnabled\":true" + "," + "\"vulnerabilityArchiveExportPath\":\"x\"" + ","
            + "\"vulnerabilityTrainingDocsPath\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabSecurityConfigurationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.autoDevopsEnabled());
        values.add(selector.autoDevopsHelpPagePath());
        values.add(selector.autoDevopsPath());
        values.add(selector.canApplyProfiles());
        values.add(selector.canEnableAutoDevops());
        values.add(selector.canEnableSpp());
        values.add(selector.canManageAttributes());
        values.add(selector.canReadAttributes());
        values.add(selector.containerScanningForRegistryEnabled());
        values.add(selector.features(GitLabSecurityScanFeatureSelector::available));
        values.add(selector.gitlabCiHistoryPath());
        values.add(selector.gitlabCiPresent());
        values.add(selector.groupFullPath());
        values.add(selector.groupManageAttributesPath());
        values.add(selector.helpPagePath());
        values.add(selector.isGitlabCom());
        values.add(selector.latestPipelinePath());
        values.add(selector.licenseConfigurationSource());
        values.add(selector.licenseScanningForCyclonedxEnabled());
        values.add(selector.maxTrackedRefs());
        values.add(selector.secretDetectionConfigurationPath());
        values.add(selector.secretPushProtectionAvailable());
        values.add(selector.secretPushProtectionEnabled());
        values.add(selector.secretPushProtectionEnforced());
        values.add(selector.secretPushProtectionLicensed());
        values.add(selector.securityScanProfilesLicensed());
        values.add(selector.securityTrainingEnabled());
        values.add(selector.upgradePath());
        values.add(selector.userIsProjectAdmin());
        values.add(selector.validityChecksAvailable());
        values.add(selector.validityChecksEnabled());
        values.add(selector.vulnerabilityArchiveExportPath());
        values.add(selector.vulnerabilityTrainingDocsPath());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecurityConfigurationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecurityConfigurationSelectorImpl::new,
                GitLabSecurityConfigurationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        "x",
                        "x",
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        List.of(true),
                        "x",
                        true,
                        "x",
                        "x",
                        "x",
                        true,
                        "x",
                        "x",
                        true,
                        1,
                        "x",
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        "x",
                        true,
                        true,
                        true,
                        "x",
                        "x");
    }
}
