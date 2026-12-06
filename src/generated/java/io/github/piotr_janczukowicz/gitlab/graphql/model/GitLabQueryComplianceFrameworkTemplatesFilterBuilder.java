package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryComplianceFrameworkTemplatesFilterBuilder {

    private String id;

    private GitLabQueryComplianceFrameworkTemplatesFilterBuilder() {}

    public static GitLabQueryComplianceFrameworkTemplatesFilterBuilder builder() {
        return new GitLabQueryComplianceFrameworkTemplatesFilterBuilder();
    }

    public static GitLabQueryComplianceFrameworkTemplatesFilterBuilder builder(final GitLabQueryComplianceFrameworkTemplatesFilter from) {
        return new GitLabQueryComplianceFrameworkTemplatesFilterBuilder()
                .id(from.id());
    }

    public GitLabQueryComplianceFrameworkTemplatesFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabQueryComplianceFrameworkTemplatesFilter build() {
        return new GitLabQueryComplianceFrameworkTemplatesFilter(id);
    }
}
