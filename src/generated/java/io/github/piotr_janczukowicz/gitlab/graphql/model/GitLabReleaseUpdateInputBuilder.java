package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabReleaseUpdateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String tagName;
    private String name;
    private String description;
    private Instant releasedAt;
    private List<String> milestones;

    private GitLabReleaseUpdateInputBuilder() {}

    public static GitLabReleaseUpdateInputBuilder builder() {
        return new GitLabReleaseUpdateInputBuilder();
    }

    public static GitLabReleaseUpdateInputBuilder builder(final GitLabReleaseUpdateInput from) {
        return new GitLabReleaseUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .tagName(from.tagName())
                .name(from.name())
                .description(from.description())
                .releasedAt(from.releasedAt())
                .milestones(from.milestones());
    }

    public GitLabReleaseUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabReleaseUpdateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabReleaseUpdateInputBuilder tagName(final String tagName) {
        this.tagName = tagName;
        return this;
    }

    public GitLabReleaseUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabReleaseUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabReleaseUpdateInputBuilder releasedAt(final Instant releasedAt) {
        this.releasedAt = releasedAt;
        return this;
    }

    public GitLabReleaseUpdateInputBuilder milestones(final List<String> milestones) {
        this.milestones = milestones;
        return this;
    }

    public GitLabReleaseUpdateInput build() {
        return new GitLabReleaseUpdateInput(clientMutationId, projectPath, tagName, name, description, releasedAt, milestones);
    }
}
