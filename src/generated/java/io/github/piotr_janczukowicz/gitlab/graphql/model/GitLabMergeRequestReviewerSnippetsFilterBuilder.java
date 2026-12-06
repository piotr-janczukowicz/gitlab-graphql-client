package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestReviewerSnippetsFilterBuilder {

    private List<String> ids;
    private GitLabVisibilityScopesEnum visibility;
    private GitLabTypeEnum type;

    private GitLabMergeRequestReviewerSnippetsFilterBuilder() {}

    public static GitLabMergeRequestReviewerSnippetsFilterBuilder builder() {
        return new GitLabMergeRequestReviewerSnippetsFilterBuilder();
    }

    public static GitLabMergeRequestReviewerSnippetsFilterBuilder builder(final GitLabMergeRequestReviewerSnippetsFilter from) {
        return new GitLabMergeRequestReviewerSnippetsFilterBuilder()
                .ids(from.ids())
                .visibility(from.visibility())
                .type(from.type());
    }

    public GitLabMergeRequestReviewerSnippetsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabMergeRequestReviewerSnippetsFilterBuilder visibility(final GitLabVisibilityScopesEnum visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabMergeRequestReviewerSnippetsFilterBuilder type(final GitLabTypeEnum type) {
        this.type = type;
        return this;
    }

    public GitLabMergeRequestReviewerSnippetsFilter build() {
        return new GitLabMergeRequestReviewerSnippetsFilter(ids, visibility, type);
    }
}
