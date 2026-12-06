package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabReleaseCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String tagName;
    private String tagMessage;
    private String ref;
    private String name;
    private String description;
    private Instant releasedAt;
    private List<String> milestones;
    private GitLabReleaseAssetsInput assets;

    private GitLabReleaseCreateInputBuilder() {}

    public static GitLabReleaseCreateInputBuilder builder() {
        return new GitLabReleaseCreateInputBuilder();
    }

    public static GitLabReleaseCreateInputBuilder builder(final GitLabReleaseCreateInput from) {
        return new GitLabReleaseCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .tagName(from.tagName())
                .tagMessage(from.tagMessage())
                .ref(from.ref())
                .name(from.name())
                .description(from.description())
                .releasedAt(from.releasedAt())
                .milestones(from.milestones())
                .assets(from.assets());
    }

    public GitLabReleaseCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabReleaseCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabReleaseCreateInputBuilder tagName(final String tagName) {
        this.tagName = tagName;
        return this;
    }

    public GitLabReleaseCreateInputBuilder tagMessage(final String tagMessage) {
        this.tagMessage = tagMessage;
        return this;
    }

    public GitLabReleaseCreateInputBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabReleaseCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabReleaseCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabReleaseCreateInputBuilder releasedAt(final Instant releasedAt) {
        this.releasedAt = releasedAt;
        return this;
    }

    public GitLabReleaseCreateInputBuilder milestones(final List<String> milestones) {
        this.milestones = milestones;
        return this;
    }

    public GitLabReleaseCreateInputBuilder assets(final GitLabReleaseAssetsInput assets) {
        this.assets = assets;
        return this;
    }

    public GitLabReleaseCreateInput build() {
        return new GitLabReleaseCreateInput(clientMutationId, projectPath, tagName, tagMessage, ref, name, description, releasedAt, milestones, assets);
    }
}
