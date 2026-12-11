package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkforceHierarchyUnitsFilterBuilder {

    private List<String> ids;

    private GitLabWorkforceHierarchyUnitsFilterBuilder() {}

    public static GitLabWorkforceHierarchyUnitsFilterBuilder builder() {
        return new GitLabWorkforceHierarchyUnitsFilterBuilder();
    }

    public static GitLabWorkforceHierarchyUnitsFilterBuilder builder(final GitLabWorkforceHierarchyUnitsFilter from) {
        return new GitLabWorkforceHierarchyUnitsFilterBuilder()
                .ids(from.ids());
    }

    public GitLabWorkforceHierarchyUnitsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabWorkforceHierarchyUnitsFilter build() {
        return new GitLabWorkforceHierarchyUnitsFilter(ids);
    }
}
