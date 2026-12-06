package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabNamespaceStatusesFilterBuilder {

    private List<String> ids;

    private GitLabNamespaceStatusesFilterBuilder() {}

    public static GitLabNamespaceStatusesFilterBuilder builder() {
        return new GitLabNamespaceStatusesFilterBuilder();
    }

    public static GitLabNamespaceStatusesFilterBuilder builder(final GitLabNamespaceStatusesFilter from) {
        return new GitLabNamespaceStatusesFilterBuilder()
                .ids(from.ids());
    }

    public GitLabNamespaceStatusesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabNamespaceStatusesFilter build() {
        return new GitLabNamespaceStatusesFilter(ids);
    }
}
