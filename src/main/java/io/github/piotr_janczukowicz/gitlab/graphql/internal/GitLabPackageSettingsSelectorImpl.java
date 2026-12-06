package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageSettingsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabPackageSettingsSelectorImpl implements GitLabPackageSettingsSelector {

    private final Cursor cursor;

    GitLabPackageSettingsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean auditEventsEnabled() {
        return cursor.requiredScalar("auditEventsEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String genericDuplicateExceptionRegex() {
        return cursor.scalar("genericDuplicateExceptionRegex", LeafType.STRING);
    }

    @Override
    public boolean genericDuplicatesAllowed() {
        return cursor.requiredScalar("genericDuplicatesAllowed", LeafType.BOOLEAN);
    }

    @Override
    public boolean lockMavenPackageRequestsForwarding() {
        return cursor.requiredScalar("lockMavenPackageRequestsForwarding", LeafType.BOOLEAN);
    }

    @Override
    public boolean lockNpmPackageRequestsForwarding() {
        return cursor.requiredScalar("lockNpmPackageRequestsForwarding", LeafType.BOOLEAN);
    }

    @Override
    public boolean lockPypiPackageRequestsForwarding() {
        return cursor.requiredScalar("lockPypiPackageRequestsForwarding", LeafType.BOOLEAN);
    }

    @Override
    public boolean lockRubygemsPackageRequestsForwarding() {
        return cursor.requiredScalar("lockRubygemsPackageRequestsForwarding", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String mavenDuplicateExceptionRegex() {
        return cursor.scalar("mavenDuplicateExceptionRegex", LeafType.STRING);
    }

    @Override
    public boolean mavenDuplicatesAllowed() {
        return cursor.requiredScalar("mavenDuplicatesAllowed", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean mavenPackageRequestsForwarding() {
        return cursor.scalar("mavenPackageRequestsForwarding", LeafType.BOOLEAN);
    }

    @Override
    public boolean mavenPackageRequestsForwardingLocked() {
        return cursor.requiredScalar("mavenPackageRequestsForwardingLocked", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean npmPackageRequestsForwarding() {
        return cursor.scalar("npmPackageRequestsForwarding", LeafType.BOOLEAN);
    }

    @Override
    public boolean npmPackageRequestsForwardingLocked() {
        return cursor.requiredScalar("npmPackageRequestsForwardingLocked", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String nugetDuplicateExceptionRegex() {
        return cursor.scalar("nugetDuplicateExceptionRegex", LeafType.STRING);
    }

    @Override
    public boolean nugetDuplicatesAllowed() {
        return cursor.requiredScalar("nugetDuplicatesAllowed", LeafType.BOOLEAN);
    }

    @Override
    public boolean nugetSymbolServerEnabled() {
        return cursor.requiredScalar("nugetSymbolServerEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean pypiPackageRequestsForwarding() {
        return cursor.scalar("pypiPackageRequestsForwarding", LeafType.BOOLEAN);
    }

    @Override
    public boolean pypiPackageRequestsForwardingLocked() {
        return cursor.requiredScalar("pypiPackageRequestsForwardingLocked", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String rubygemsDuplicateExceptionRegex() {
        return cursor.scalar("rubygemsDuplicateExceptionRegex", LeafType.STRING);
    }

    @Override
    public boolean rubygemsDuplicatesAllowed() {
        return cursor.requiredScalar("rubygemsDuplicatesAllowed", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean rubygemsPackageRequestsForwarding() {
        return cursor.scalar("rubygemsPackageRequestsForwarding", LeafType.BOOLEAN);
    }

    @Override
    public boolean rubygemsPackageRequestsForwardingLocked() {
        return cursor.requiredScalar("rubygemsPackageRequestsForwardingLocked", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String terraformModuleDuplicateExceptionRegex() {
        return cursor.scalar("terraformModuleDuplicateExceptionRegex", LeafType.STRING);
    }

    @Override
    public boolean terraformModuleDuplicatesAllowed() {
        return cursor.requiredScalar("terraformModuleDuplicatesAllowed", LeafType.BOOLEAN);
    }
}
