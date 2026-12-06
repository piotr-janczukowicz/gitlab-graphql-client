package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUserCoreSnippetsFilterBuilder {

    private List<String> ids;
    private GitLabVisibilityScopesEnum visibility;
    private GitLabTypeEnum type;

    private GitLabUserCoreSnippetsFilterBuilder() {}

    public static GitLabUserCoreSnippetsFilterBuilder builder() {
        return new GitLabUserCoreSnippetsFilterBuilder();
    }

    public static GitLabUserCoreSnippetsFilterBuilder builder(final GitLabUserCoreSnippetsFilter from) {
        return new GitLabUserCoreSnippetsFilterBuilder()
                .ids(from.ids())
                .visibility(from.visibility())
                .type(from.type());
    }

    public GitLabUserCoreSnippetsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabUserCoreSnippetsFilterBuilder visibility(final GitLabVisibilityScopesEnum visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabUserCoreSnippetsFilterBuilder type(final GitLabTypeEnum type) {
        this.type = type;
        return this;
    }

    public GitLabUserCoreSnippetsFilter build() {
        return new GitLabUserCoreSnippetsFilter(ids, visibility, type);
    }
}
