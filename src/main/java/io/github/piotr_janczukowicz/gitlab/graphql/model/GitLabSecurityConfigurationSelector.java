package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabSecurityConfigurationSelector {

    @Nullable Boolean autoDevopsEnabled();

    @Nullable String autoDevopsHelpPagePath();

    @Nullable String autoDevopsPath();

    boolean canApplyProfiles();

    boolean canEnableAutoDevops();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.11")
    @Nullable Boolean canEnableSpp();

    boolean canManageAttributes();

    boolean canReadAttributes();

    @Nullable Boolean containerScanningForRegistryEnabled();

    <R extends @Nullable Object> List<R> features(Function<GitLabSecurityScanFeatureSelector, R> selection);

    @Nullable String gitlabCiHistoryPath();

    boolean gitlabCiPresent();

    @Nullable String groupFullPath();

    @Nullable String groupManageAttributesPath();

    @Nullable String helpPagePath();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.11")
    @Nullable Boolean isGitlabCom();

    @Nullable String latestPipelinePath();

    @Nullable String licenseConfigurationSource();

    @Nullable Boolean licenseScanningForCyclonedxEnabled();

    @Nullable Integer maxTrackedRefs();

    @Nullable String secretDetectionConfigurationPath();

    boolean secretPushProtectionAvailable();

    @Nullable Boolean secretPushProtectionEnabled();

    @Nullable Boolean secretPushProtectionEnforced();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.11")
    @Nullable Boolean secretPushProtectionLicensed();

    boolean securityScanProfilesLicensed();

    boolean securityTrainingEnabled();

    @Nullable String upgradePath();

    boolean userIsProjectAdmin();

    @Nullable Boolean validityChecksAvailable();

    @Nullable Boolean validityChecksEnabled();

    @Nullable String vulnerabilityArchiveExportPath();

    @Nullable String vulnerabilityTrainingDocsPath();
}
