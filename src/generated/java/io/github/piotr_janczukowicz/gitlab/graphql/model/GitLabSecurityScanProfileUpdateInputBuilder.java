package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSecurityScanProfileUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String name;
    private String description;
    private List<GitLabSecurityScanProfileTriggerInput> triggers;
    private Boolean stripDefaults;

    private GitLabSecurityScanProfileUpdateInputBuilder() {}

    public static GitLabSecurityScanProfileUpdateInputBuilder builder() {
        return new GitLabSecurityScanProfileUpdateInputBuilder();
    }

    public static GitLabSecurityScanProfileUpdateInputBuilder builder(final GitLabSecurityScanProfileUpdateInput from) {
        return new GitLabSecurityScanProfileUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .triggers(from.triggers())
                .stripDefaults(from.stripDefaults());
    }

    public GitLabSecurityScanProfileUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityScanProfileUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabSecurityScanProfileUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabSecurityScanProfileUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabSecurityScanProfileUpdateInputBuilder triggers(final List<GitLabSecurityScanProfileTriggerInput> triggers) {
        this.triggers = triggers;
        return this;
    }

    public GitLabSecurityScanProfileUpdateInputBuilder stripDefaults(final Boolean stripDefaults) {
        this.stripDefaults = stripDefaults;
        return this;
    }

    public GitLabSecurityScanProfileUpdateInput build() {
        return new GitLabSecurityScanProfileUpdateInput(clientMutationId, id, name, description, triggers, stripDefaults);
    }
}
