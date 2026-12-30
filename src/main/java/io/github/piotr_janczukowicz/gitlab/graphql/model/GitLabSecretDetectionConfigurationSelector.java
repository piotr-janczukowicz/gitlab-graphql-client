package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabSecretDetectionConfigurationSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean enableGss();

    List<String> excludedPaths();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String gssAnalyzerVersion();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean gssEnableGenericSecrets();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabSecurityScanProfileGssMinConfidence gssMinConfidence();

    @Nullable Boolean historicScan();

    @Nullable GitLabSecurityScanProfileImageSuffix imageSuffix();

    @Nullable String logOptions();

    @Nullable String rulesetGitReference();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    List<String> runnerTags();

    @Nullable String secureAnalyzersPrefix();
}
