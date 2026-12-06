package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAddOnUserSnippetsFilterBuilder {

    private List<String> ids;
    private GitLabVisibilityScopesEnum visibility;
    private GitLabTypeEnum type;

    private GitLabAddOnUserSnippetsFilterBuilder() {}

    public static GitLabAddOnUserSnippetsFilterBuilder builder() {
        return new GitLabAddOnUserSnippetsFilterBuilder();
    }

    public static GitLabAddOnUserSnippetsFilterBuilder builder(final GitLabAddOnUserSnippetsFilter from) {
        return new GitLabAddOnUserSnippetsFilterBuilder()
                .ids(from.ids())
                .visibility(from.visibility())
                .type(from.type());
    }

    public GitLabAddOnUserSnippetsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabAddOnUserSnippetsFilterBuilder visibility(final GitLabVisibilityScopesEnum visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabAddOnUserSnippetsFilterBuilder type(final GitLabTypeEnum type) {
        this.type = type;
        return this;
    }

    public GitLabAddOnUserSnippetsFilter build() {
        return new GitLabAddOnUserSnippetsFilter(ids, visibility, type);
    }
}
