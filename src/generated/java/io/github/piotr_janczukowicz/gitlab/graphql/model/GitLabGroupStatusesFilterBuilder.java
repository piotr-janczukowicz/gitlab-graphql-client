package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupStatusesFilterBuilder {

    private List<String> ids;

    private GitLabGroupStatusesFilterBuilder() {}

    public static GitLabGroupStatusesFilterBuilder builder() {
        return new GitLabGroupStatusesFilterBuilder();
    }

    public static GitLabGroupStatusesFilterBuilder builder(final GitLabGroupStatusesFilter from) {
        return new GitLabGroupStatusesFilterBuilder()
                .ids(from.ids());
    }

    public GitLabGroupStatusesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGroupStatusesFilter build() {
        return new GitLabGroupStatusesFilter(ids);
    }
}
