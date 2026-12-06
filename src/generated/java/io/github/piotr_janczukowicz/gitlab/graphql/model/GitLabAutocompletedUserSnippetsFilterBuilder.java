package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAutocompletedUserSnippetsFilterBuilder {

    private List<String> ids;
    private GitLabVisibilityScopesEnum visibility;
    private GitLabTypeEnum type;

    private GitLabAutocompletedUserSnippetsFilterBuilder() {}

    public static GitLabAutocompletedUserSnippetsFilterBuilder builder() {
        return new GitLabAutocompletedUserSnippetsFilterBuilder();
    }

    public static GitLabAutocompletedUserSnippetsFilterBuilder builder(final GitLabAutocompletedUserSnippetsFilter from) {
        return new GitLabAutocompletedUserSnippetsFilterBuilder()
                .ids(from.ids())
                .visibility(from.visibility())
                .type(from.type());
    }

    public GitLabAutocompletedUserSnippetsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabAutocompletedUserSnippetsFilterBuilder visibility(final GitLabVisibilityScopesEnum visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabAutocompletedUserSnippetsFilterBuilder type(final GitLabTypeEnum type) {
        this.type = type;
        return this;
    }

    public GitLabAutocompletedUserSnippetsFilter build() {
        return new GitLabAutocompletedUserSnippetsFilter(ids, visibility, type);
    }
}
