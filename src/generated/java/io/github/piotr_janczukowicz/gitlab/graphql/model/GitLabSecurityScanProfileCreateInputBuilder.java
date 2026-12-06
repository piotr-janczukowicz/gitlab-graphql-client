package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSecurityScanProfileCreateInputBuilder {

    private String clientMutationId;
    private String namespaceId;
    private GitLabSecurityScanProfileType scanType;
    private String name;
    private String description;
    private List<GitLabSecurityScanProfileTriggerInput> triggers;
    private Boolean stripDefaults;

    private GitLabSecurityScanProfileCreateInputBuilder() {}

    public static GitLabSecurityScanProfileCreateInputBuilder builder() {
        return new GitLabSecurityScanProfileCreateInputBuilder();
    }

    public static GitLabSecurityScanProfileCreateInputBuilder builder(final GitLabSecurityScanProfileCreateInput from) {
        return new GitLabSecurityScanProfileCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespaceId(from.namespaceId())
                .scanType(from.scanType())
                .name(from.name())
                .description(from.description())
                .triggers(from.triggers())
                .stripDefaults(from.stripDefaults());
    }

    public GitLabSecurityScanProfileCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityScanProfileCreateInputBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabSecurityScanProfileCreateInputBuilder scanType(final GitLabSecurityScanProfileType scanType) {
        this.scanType = scanType;
        return this;
    }

    public GitLabSecurityScanProfileCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabSecurityScanProfileCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabSecurityScanProfileCreateInputBuilder triggers(final List<GitLabSecurityScanProfileTriggerInput> triggers) {
        this.triggers = triggers;
        return this;
    }

    public GitLabSecurityScanProfileCreateInputBuilder stripDefaults(final Boolean stripDefaults) {
        this.stripDefaults = stripDefaults;
        return this;
    }

    public GitLabSecurityScanProfileCreateInput build() {
        return new GitLabSecurityScanProfileCreateInput(clientMutationId, namespaceId, scanType, name, description, triggers, stripDefaults);
    }
}
