package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiNamespaceSettingsSelector {

    boolean aiCatalogRestrictedToGroupHierarchy();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean duoProjectMemoryEnabled();

    boolean duoWorkflowMcpEnabled();

    boolean externalAgentAuditEventContentEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean fileAttachmentsAllowed();

    GitLabPromptInjectionProtectionLevel promptInjectionProtectionLevel();

    boolean webSearchEnabled();
}
