package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDuoSettingsSelector {

    @Nullable Integer aiGatewayTimeoutSeconds();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String aiGatewayUrl();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean allowAllUnixSockets();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean allowProjectExtension();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String claudeOauthApplicationId();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String duoAgentPlatformServiceUrl();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean duoCliEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean duoCoreFeaturesEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean duoProjectMemoryEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean includeRecommendedAllowed();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabAccessLevelEnum minimumAccessLevelEnableOnProjects();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabAccessLevelEnum minimumAccessLevelExecute();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabAccessLevelEnum minimumAccessLevelExecuteAsync();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabAccessLevelEnum minimumAccessLevelManage();

    @Nullable Boolean requireSandbox();

    @Nullable Boolean selfHostedDuoAgentPlatformServiceSecure();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    Instant updatedAt();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean webSearchEnabled();
}
