package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectSnippetsFilterBuilder {

    private List<String> ids;
    private GitLabVisibilityScopesEnum visibility;

    private GitLabProjectSnippetsFilterBuilder() {}

    public static GitLabProjectSnippetsFilterBuilder builder() {
        return new GitLabProjectSnippetsFilterBuilder();
    }

    public static GitLabProjectSnippetsFilterBuilder builder(final GitLabProjectSnippetsFilter from) {
        return new GitLabProjectSnippetsFilterBuilder()
                .ids(from.ids())
                .visibility(from.visibility());
    }

    public GitLabProjectSnippetsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabProjectSnippetsFilterBuilder visibility(final GitLabVisibilityScopesEnum visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabProjectSnippetsFilter build() {
        return new GitLabProjectSnippetsFilter(ids, visibility);
    }
}
