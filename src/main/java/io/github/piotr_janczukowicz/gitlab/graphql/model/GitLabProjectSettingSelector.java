package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabProjectSettingSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean aiAuditEventsStorageEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean aiGovernanceDapDashboardEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean aiGovernanceExternalAgentsDashboardEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean aiGovernanceMcpAuditingEnabled();

    @Nullable Boolean duoAutoModeEnabled();

    <R extends @Nullable Object> @Nullable R duoContextExclusionSettings(
            Function<GitLabDuoContextExclusionSettingsSelector, R> selection);

    @Nullable Boolean duoFeaturesEnabled();

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    @Nullable Boolean toolApprovalForSessionEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean webBasedCommitSigningEnabled();
}
