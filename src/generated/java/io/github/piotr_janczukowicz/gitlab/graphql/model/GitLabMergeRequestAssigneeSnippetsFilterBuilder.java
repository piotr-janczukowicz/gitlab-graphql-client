package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestAssigneeSnippetsFilterBuilder {

    private List<String> ids;
    private GitLabVisibilityScopesEnum visibility;
    private GitLabTypeEnum type;

    private GitLabMergeRequestAssigneeSnippetsFilterBuilder() {}

    public static GitLabMergeRequestAssigneeSnippetsFilterBuilder builder() {
        return new GitLabMergeRequestAssigneeSnippetsFilterBuilder();
    }

    public static GitLabMergeRequestAssigneeSnippetsFilterBuilder builder(final GitLabMergeRequestAssigneeSnippetsFilter from) {
        return new GitLabMergeRequestAssigneeSnippetsFilterBuilder()
                .ids(from.ids())
                .visibility(from.visibility())
                .type(from.type());
    }

    public GitLabMergeRequestAssigneeSnippetsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabMergeRequestAssigneeSnippetsFilterBuilder visibility(final GitLabVisibilityScopesEnum visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabMergeRequestAssigneeSnippetsFilterBuilder type(final GitLabTypeEnum type) {
        this.type = type;
        return this;
    }

    public GitLabMergeRequestAssigneeSnippetsFilter build() {
        return new GitLabMergeRequestAssigneeSnippetsFilter(ids, visibility, type);
    }
}
