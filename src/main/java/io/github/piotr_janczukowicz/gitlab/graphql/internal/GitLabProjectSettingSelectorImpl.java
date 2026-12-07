package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoContextExclusionSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSettingSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabProjectSettingSelectorImpl implements GitLabProjectSettingSelector {

    private final Cursor cursor;

    GitLabProjectSettingSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean aiAuditEventsStorageEnabled() {
        return cursor.scalar("aiAuditEventsStorageEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean aiGovernanceDapDashboardEnabled() {
        return cursor.scalar("aiGovernanceDapDashboardEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean aiGovernanceExternalAgentsDashboardEnabled() {
        return cursor.scalar("aiGovernanceExternalAgentsDashboardEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean aiGovernanceMcpAuditingEnabled() {
        return cursor.scalar("aiGovernanceMcpAuditingEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean duoAutoModeEnabled() {
        return cursor.scalar("duoAutoModeEnabled", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R duoContextExclusionSettings(
            final Function<GitLabDuoContextExclusionSettingsSelector, R> selection) {
        return cursor.object(
                "duoContextExclusionSettings",
                child -> selection.apply(new GitLabDuoContextExclusionSettingsSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean duoFeaturesEnabled() {
        return cursor.scalar("duoFeaturesEnabled", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean toolApprovalForSessionEnabled() {
        return cursor.scalar("toolApprovalForSessionEnabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean webBasedCommitSigningEnabled() {
        return cursor.requiredScalar("webBasedCommitSigningEnabled", LeafType.BOOLEAN);
    }
}
