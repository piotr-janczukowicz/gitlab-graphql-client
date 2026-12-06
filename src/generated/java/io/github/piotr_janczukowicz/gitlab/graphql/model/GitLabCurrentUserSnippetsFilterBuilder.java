package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCurrentUserSnippetsFilterBuilder {

    private List<String> ids;
    private GitLabVisibilityScopesEnum visibility;
    private GitLabTypeEnum type;

    private GitLabCurrentUserSnippetsFilterBuilder() {}

    public static GitLabCurrentUserSnippetsFilterBuilder builder() {
        return new GitLabCurrentUserSnippetsFilterBuilder();
    }

    public static GitLabCurrentUserSnippetsFilterBuilder builder(final GitLabCurrentUserSnippetsFilter from) {
        return new GitLabCurrentUserSnippetsFilterBuilder()
                .ids(from.ids())
                .visibility(from.visibility())
                .type(from.type());
    }

    public GitLabCurrentUserSnippetsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabCurrentUserSnippetsFilterBuilder visibility(final GitLabVisibilityScopesEnum visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabCurrentUserSnippetsFilterBuilder type(final GitLabTypeEnum type) {
        this.type = type;
        return this;
    }

    public GitLabCurrentUserSnippetsFilter build() {
        return new GitLabCurrentUserSnippetsFilter(ids, visibility, type);
    }
}
