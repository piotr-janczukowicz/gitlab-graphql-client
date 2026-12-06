package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAiDomainSettingsInstanceUpdateInputBuilder {

    private String clientMutationId;
    private GitLabAiDomainSettingAction action;
    private GitLabAiDomainSettingType domainSettingType;
    private List<String> domains;

    private GitLabAiDomainSettingsInstanceUpdateInputBuilder() {}

    public static GitLabAiDomainSettingsInstanceUpdateInputBuilder builder() {
        return new GitLabAiDomainSettingsInstanceUpdateInputBuilder();
    }

    public static GitLabAiDomainSettingsInstanceUpdateInputBuilder builder(final GitLabAiDomainSettingsInstanceUpdateInput from) {
        return new GitLabAiDomainSettingsInstanceUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .action(from.action())
                .domainSettingType(from.domainSettingType())
                .domains(from.domains());
    }

    public GitLabAiDomainSettingsInstanceUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiDomainSettingsInstanceUpdateInputBuilder action(final GitLabAiDomainSettingAction action) {
        this.action = action;
        return this;
    }

    public GitLabAiDomainSettingsInstanceUpdateInputBuilder domainSettingType(final GitLabAiDomainSettingType domainSettingType) {
        this.domainSettingType = domainSettingType;
        return this;
    }

    public GitLabAiDomainSettingsInstanceUpdateInputBuilder domains(final List<String> domains) {
        this.domains = domains;
        return this;
    }

    public GitLabAiDomainSettingsInstanceUpdateInput build() {
        return new GitLabAiDomainSettingsInstanceUpdateInput(clientMutationId, action, domainSettingType, domains);
    }
}
