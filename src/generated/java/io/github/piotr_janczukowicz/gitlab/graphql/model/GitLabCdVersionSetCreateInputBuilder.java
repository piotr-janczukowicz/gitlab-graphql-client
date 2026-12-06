package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCdVersionSetCreateInputBuilder {

    private String clientMutationId;
    private String applicationId;
    private String name;
    private String description;
    private List<String> versionIds;

    private GitLabCdVersionSetCreateInputBuilder() {}

    public static GitLabCdVersionSetCreateInputBuilder builder() {
        return new GitLabCdVersionSetCreateInputBuilder();
    }

    public static GitLabCdVersionSetCreateInputBuilder builder(final GitLabCdVersionSetCreateInput from) {
        return new GitLabCdVersionSetCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .applicationId(from.applicationId())
                .name(from.name())
                .description(from.description())
                .versionIds(from.versionIds());
    }

    public GitLabCdVersionSetCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCdVersionSetCreateInputBuilder applicationId(final String applicationId) {
        this.applicationId = applicationId;
        return this;
    }

    public GitLabCdVersionSetCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCdVersionSetCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCdVersionSetCreateInputBuilder versionIds(final List<String> versionIds) {
        this.versionIds = versionIds;
        return this;
    }

    public GitLabCdVersionSetCreateInput build() {
        return new GitLabCdVersionSetCreateInput(clientMutationId, applicationId, name, description, versionIds);
    }
}
