package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCdApplicationCreateInputBuilder {

    private String clientMutationId;
    private String organizationId;
    private String name;
    private String description;
    private List<GitLabCdServiceInput> services;

    private GitLabCdApplicationCreateInputBuilder() {}

    public static GitLabCdApplicationCreateInputBuilder builder() {
        return new GitLabCdApplicationCreateInputBuilder();
    }

    public static GitLabCdApplicationCreateInputBuilder builder(final GitLabCdApplicationCreateInput from) {
        return new GitLabCdApplicationCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .organizationId(from.organizationId())
                .name(from.name())
                .description(from.description())
                .services(from.services());
    }

    public GitLabCdApplicationCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCdApplicationCreateInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabCdApplicationCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCdApplicationCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCdApplicationCreateInputBuilder services(final List<GitLabCdServiceInput> services) {
        this.services = services;
        return this;
    }

    public GitLabCdApplicationCreateInput build() {
        return new GitLabCdApplicationCreateInput(clientMutationId, organizationId, name, description, services);
    }
}
