package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityConfigurationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanFeatureSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityConfigurationSelectorImpl implements GitLabSecurityConfigurationSelector {

    private final Cursor cursor;

    GitLabSecurityConfigurationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean autoDevopsEnabled() {
        return cursor.scalar("autoDevopsEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String autoDevopsHelpPagePath() {
        return cursor.scalar("autoDevopsHelpPagePath", LeafType.STRING);
    }

    @Override
    public @Nullable String autoDevopsPath() {
        return cursor.scalar("autoDevopsPath", LeafType.STRING);
    }

    @Override
    public boolean canApplyProfiles() {
        return cursor.requiredScalar("canApplyProfiles", LeafType.BOOLEAN);
    }

    @Override
    public boolean canEnableAutoDevops() {
        return cursor.requiredScalar("canEnableAutoDevops", LeafType.BOOLEAN);
    }

    @Deprecated(since = "18.11")
    @Override
    public @Nullable Boolean canEnableSpp() {
        return cursor.scalar("canEnableSpp", LeafType.BOOLEAN);
    }

    @Override
    public boolean canManageAttributes() {
        return cursor.requiredScalar("canManageAttributes", LeafType.BOOLEAN);
    }

    @Override
    public boolean canReadAttributes() {
        return cursor.requiredScalar("canReadAttributes", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean containerScanningForRegistryEnabled() {
        return cursor.scalar("containerScanningForRegistryEnabled", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> List<R> features(
            final Function<GitLabSecurityScanFeatureSelector, R> selection) {
        return cursor.requiredList(
                "features", child -> selection.apply(new GitLabSecurityScanFeatureSelectorImpl(child)));
    }

    @Override
    public @Nullable String gitlabCiHistoryPath() {
        return cursor.scalar("gitlabCiHistoryPath", LeafType.STRING);
    }

    @Override
    public boolean gitlabCiPresent() {
        return cursor.requiredScalar("gitlabCiPresent", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String groupFullPath() {
        return cursor.scalar("groupFullPath", LeafType.STRING);
    }

    @Override
    public @Nullable String groupManageAttributesPath() {
        return cursor.scalar("groupManageAttributesPath", LeafType.STRING);
    }

    @Override
    public @Nullable String helpPagePath() {
        return cursor.scalar("helpPagePath", LeafType.STRING);
    }

    @Deprecated(since = "18.11")
    @Override
    public @Nullable Boolean isGitlabCom() {
        return cursor.scalar("isGitlabCom", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String latestPipelinePath() {
        return cursor.scalar("latestPipelinePath", LeafType.STRING);
    }

    @Override
    public @Nullable String licenseConfigurationSource() {
        return cursor.scalar("licenseConfigurationSource", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean licenseScanningForCyclonedxEnabled() {
        return cursor.scalar("licenseScanningForCyclonedxEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Integer maxTrackedRefs() {
        return cursor.scalar("maxTrackedRefs", LeafType.INT);
    }

    @Override
    public @Nullable String secretDetectionConfigurationPath() {
        return cursor.scalar("secretDetectionConfigurationPath", LeafType.STRING);
    }

    @Override
    public boolean secretPushProtectionAvailable() {
        return cursor.requiredScalar("secretPushProtectionAvailable", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean secretPushProtectionEnabled() {
        return cursor.scalar("secretPushProtectionEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean secretPushProtectionEnforced() {
        return cursor.scalar("secretPushProtectionEnforced", LeafType.BOOLEAN);
    }

    @Deprecated(since = "18.11")
    @Override
    public @Nullable Boolean secretPushProtectionLicensed() {
        return cursor.scalar("secretPushProtectionLicensed", LeafType.BOOLEAN);
    }

    @Override
    public boolean securityScanProfilesLicensed() {
        return cursor.requiredScalar("securityScanProfilesLicensed", LeafType.BOOLEAN);
    }

    @Override
    public boolean securityTrainingEnabled() {
        return cursor.requiredScalar("securityTrainingEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String upgradePath() {
        return cursor.scalar("upgradePath", LeafType.STRING);
    }

    @Override
    public boolean userIsProjectAdmin() {
        return cursor.requiredScalar("userIsProjectAdmin", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean validityChecksAvailable() {
        return cursor.scalar("validityChecksAvailable", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean validityChecksEnabled() {
        return cursor.scalar("validityChecksEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String vulnerabilityArchiveExportPath() {
        return cursor.scalar("vulnerabilityArchiveExportPath", LeafType.STRING);
    }

    @Override
    public @Nullable String vulnerabilityTrainingDocsPath() {
        return cursor.scalar("vulnerabilityTrainingDocsPath", LeafType.STRING);
    }
}
