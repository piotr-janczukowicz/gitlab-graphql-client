package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAttributeFilterInputBuilder {

    private GitLabAttributeFilterOperator operator;
    private List<String> attributes;

    private GitLabAttributeFilterInputBuilder() {}

    public static GitLabAttributeFilterInputBuilder builder() {
        return new GitLabAttributeFilterInputBuilder();
    }

    public static GitLabAttributeFilterInputBuilder builder(final GitLabAttributeFilterInput from) {
        return new GitLabAttributeFilterInputBuilder()
                .operator(from.operator())
                .attributes(from.attributes());
    }

    public GitLabAttributeFilterInputBuilder operator(final GitLabAttributeFilterOperator operator) {
        this.operator = operator;
        return this;
    }

    public GitLabAttributeFilterInputBuilder attributes(final List<String> attributes) {
        this.attributes = attributes;
        return this;
    }

    public GitLabAttributeFilterInput build() {
        return new GitLabAttributeFilterInput(operator, attributes);
    }
}
