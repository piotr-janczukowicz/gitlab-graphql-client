package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestAuthorSnippetsFilterBuilder {

    private List<String> ids;
    private GitLabVisibilityScopesEnum visibility;
    private GitLabTypeEnum type;

    private GitLabMergeRequestAuthorSnippetsFilterBuilder() {}

    public static GitLabMergeRequestAuthorSnippetsFilterBuilder builder() {
        return new GitLabMergeRequestAuthorSnippetsFilterBuilder();
    }

    public static GitLabMergeRequestAuthorSnippetsFilterBuilder builder(final GitLabMergeRequestAuthorSnippetsFilter from) {
        return new GitLabMergeRequestAuthorSnippetsFilterBuilder()
                .ids(from.ids())
                .visibility(from.visibility())
                .type(from.type());
    }

    public GitLabMergeRequestAuthorSnippetsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabMergeRequestAuthorSnippetsFilterBuilder visibility(final GitLabVisibilityScopesEnum visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabMergeRequestAuthorSnippetsFilterBuilder type(final GitLabTypeEnum type) {
        this.type = type;
        return this;
    }

    public GitLabMergeRequestAuthorSnippetsFilter build() {
        return new GitLabMergeRequestAuthorSnippetsFilter(ids, visibility, type);
    }
}
