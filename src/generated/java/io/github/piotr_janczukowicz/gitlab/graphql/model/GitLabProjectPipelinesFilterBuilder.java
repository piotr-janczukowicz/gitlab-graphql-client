package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabProjectPipelinesFilterBuilder {

    private GitLabPipelineStatusEnum status;
    private GitLabPipelineScopeEnum scope;
    private String ref;
    private GitLabRefType refType;
    private String sha;
    private String source;
    private List<String> ids;
    private Instant updatedAfter;
    private Instant updatedBefore;
    private String username;
    private String name;

    private GitLabProjectPipelinesFilterBuilder() {}

    public static GitLabProjectPipelinesFilterBuilder builder() {
        return new GitLabProjectPipelinesFilterBuilder();
    }

    public static GitLabProjectPipelinesFilterBuilder builder(final GitLabProjectPipelinesFilter from) {
        return new GitLabProjectPipelinesFilterBuilder()
                .status(from.status())
                .scope(from.scope())
                .ref(from.ref())
                .refType(from.refType())
                .sha(from.sha())
                .source(from.source())
                .ids(from.ids())
                .updatedAfter(from.updatedAfter())
                .updatedBefore(from.updatedBefore())
                .username(from.username())
                .name(from.name());
    }

    public GitLabProjectPipelinesFilterBuilder status(final GitLabPipelineStatusEnum status) {
        this.status = status;
        return this;
    }

    public GitLabProjectPipelinesFilterBuilder scope(final GitLabPipelineScopeEnum scope) {
        this.scope = scope;
        return this;
    }

    public GitLabProjectPipelinesFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectPipelinesFilterBuilder refType(final GitLabRefType refType) {
        this.refType = refType;
        return this;
    }

    public GitLabProjectPipelinesFilterBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabProjectPipelinesFilterBuilder source(final String source) {
        this.source = source;
        return this;
    }

    public GitLabProjectPipelinesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabProjectPipelinesFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabProjectPipelinesFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabProjectPipelinesFilterBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabProjectPipelinesFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectPipelinesFilter build() {
        return new GitLabProjectPipelinesFilter(status, scope, ref, refType, sha, source, ids, updatedAfter, updatedBefore, username, name);
    }
}
