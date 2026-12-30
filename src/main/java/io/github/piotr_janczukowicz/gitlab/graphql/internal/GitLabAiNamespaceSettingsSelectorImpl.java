package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiNamespaceSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPromptInjectionProtectionLevel;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabAiNamespaceSettingsSelectorImpl implements GitLabAiNamespaceSettingsSelector {

    private final Cursor cursor;

    GitLabAiNamespaceSettingsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean aiCatalogRestrictedToGroupHierarchy() {
        return cursor.requiredScalar("aiCatalogRestrictedToGroupHierarchy", LeafType.BOOLEAN);
    }

    @Override
    public boolean duoProjectMemoryEnabled() {
        return cursor.requiredScalar("duoProjectMemoryEnabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean duoWorkflowMcpEnabled() {
        return cursor.requiredScalar("duoWorkflowMcpEnabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean externalAgentAuditEventContentEnabled() {
        return cursor.requiredScalar("externalAgentAuditEventContentEnabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean fileAttachmentsAllowed() {
        return cursor.requiredScalar("fileAttachmentsAllowed", LeafType.BOOLEAN);
    }

    @Override
    public GitLabPromptInjectionProtectionLevel promptInjectionProtectionLevel() {
        return cursor.requiredScalar(
                "promptInjectionProtectionLevel",
                LeafType.ofEnum(
                        GitLabPromptInjectionProtectionLevel::of, GitLabPromptInjectionProtectionLevel.NO_CHECKS));
    }

    @Override
    public boolean webSearchEnabled() {
        return cursor.requiredScalar("webSearchEnabled", LeafType.BOOLEAN);
    }
}
