package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryAddOnPurchasesFilterBuilder {

    private String namespaceId;

    private GitLabQueryAddOnPurchasesFilterBuilder() {}

    public static GitLabQueryAddOnPurchasesFilterBuilder builder() {
        return new GitLabQueryAddOnPurchasesFilterBuilder();
    }

    public static GitLabQueryAddOnPurchasesFilterBuilder builder(final GitLabQueryAddOnPurchasesFilter from) {
        return new GitLabQueryAddOnPurchasesFilterBuilder()
                .namespaceId(from.namespaceId());
    }

    public GitLabQueryAddOnPurchasesFilterBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabQueryAddOnPurchasesFilter build() {
        return new GitLabQueryAddOnPurchasesFilter(namespaceId);
    }
}
