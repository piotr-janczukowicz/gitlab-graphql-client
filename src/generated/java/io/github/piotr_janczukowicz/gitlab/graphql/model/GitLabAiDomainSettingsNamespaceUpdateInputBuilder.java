package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAiDomainSettingsNamespaceUpdateInputBuilder {

    private String clientMutationId;
    private GitLabAiDomainSettingAction action;
    private GitLabAiDomainSettingType domainSettingType;
    private List<String> domains;
    private String namespaceId;

    private GitLabAiDomainSettingsNamespaceUpdateInputBuilder() {}

    public static GitLabAiDomainSettingsNamespaceUpdateInputBuilder builder() {
        return new GitLabAiDomainSettingsNamespaceUpdateInputBuilder();
    }

    public static GitLabAiDomainSettingsNamespaceUpdateInputBuilder builder(final GitLabAiDomainSettingsNamespaceUpdateInput from) {
        return new GitLabAiDomainSettingsNamespaceUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .action(from.action())
                .domainSettingType(from.domainSettingType())
                .domains(from.domains())
                .namespaceId(from.namespaceId());
    }

    public GitLabAiDomainSettingsNamespaceUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiDomainSettingsNamespaceUpdateInputBuilder action(final GitLabAiDomainSettingAction action) {
        this.action = action;
        return this;
    }

    public GitLabAiDomainSettingsNamespaceUpdateInputBuilder domainSettingType(final GitLabAiDomainSettingType domainSettingType) {
        this.domainSettingType = domainSettingType;
        return this;
    }

    public GitLabAiDomainSettingsNamespaceUpdateInputBuilder domains(final List<String> domains) {
        this.domains = domains;
        return this;
    }

    public GitLabAiDomainSettingsNamespaceUpdateInputBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabAiDomainSettingsNamespaceUpdateInput build() {
        return new GitLabAiDomainSettingsNamespaceUpdateInput(clientMutationId, action, domainSettingType, domains, namespaceId);
    }
}
