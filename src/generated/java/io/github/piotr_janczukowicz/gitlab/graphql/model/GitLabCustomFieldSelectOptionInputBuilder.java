package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCustomFieldSelectOptionInputBuilder {

    private String id;
    private String value;

    private GitLabCustomFieldSelectOptionInputBuilder() {}

    public static GitLabCustomFieldSelectOptionInputBuilder builder() {
        return new GitLabCustomFieldSelectOptionInputBuilder();
    }

    public static GitLabCustomFieldSelectOptionInputBuilder builder(final GitLabCustomFieldSelectOptionInput from) {
        return new GitLabCustomFieldSelectOptionInputBuilder()
                .id(from.id())
                .value(from.value());
    }

    public GitLabCustomFieldSelectOptionInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabCustomFieldSelectOptionInputBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabCustomFieldSelectOptionInput build() {
        return new GitLabCustomFieldSelectOptionInput(id, value);
    }
}
