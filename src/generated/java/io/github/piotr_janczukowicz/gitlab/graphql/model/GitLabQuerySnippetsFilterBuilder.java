package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabQuerySnippetsFilterBuilder {

    private List<String> ids;
    private GitLabVisibilityScopesEnum visibility;
    private String authorId;
    private String projectId;
    private GitLabTypeEnum type;
    private Boolean explore;

    private GitLabQuerySnippetsFilterBuilder() {}

    public static GitLabQuerySnippetsFilterBuilder builder() {
        return new GitLabQuerySnippetsFilterBuilder();
    }

    public static GitLabQuerySnippetsFilterBuilder builder(final GitLabQuerySnippetsFilter from) {
        return new GitLabQuerySnippetsFilterBuilder()
                .ids(from.ids())
                .visibility(from.visibility())
                .authorId(from.authorId())
                .projectId(from.projectId())
                .type(from.type())
                .explore(from.explore());
    }

    public GitLabQuerySnippetsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabQuerySnippetsFilterBuilder visibility(final GitLabVisibilityScopesEnum visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabQuerySnippetsFilterBuilder authorId(final String authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabQuerySnippetsFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabQuerySnippetsFilterBuilder type(final GitLabTypeEnum type) {
        this.type = type;
        return this;
    }

    public GitLabQuerySnippetsFilterBuilder explore(final Boolean explore) {
        this.explore = explore;
        return this;
    }

    public GitLabQuerySnippetsFilter build() {
        return new GitLabQuerySnippetsFilter(ids, visibility, authorId, projectId, type, explore);
    }
}
