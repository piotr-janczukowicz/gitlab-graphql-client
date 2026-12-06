package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupCustomEmojiFilterBuilder {

    private Boolean includeAncestorGroups;

    private GitLabGroupCustomEmojiFilterBuilder() {}

    public static GitLabGroupCustomEmojiFilterBuilder builder() {
        return new GitLabGroupCustomEmojiFilterBuilder();
    }

    public static GitLabGroupCustomEmojiFilterBuilder builder(final GitLabGroupCustomEmojiFilter from) {
        return new GitLabGroupCustomEmojiFilterBuilder()
                .includeAncestorGroups(from.includeAncestorGroups());
    }

    public GitLabGroupCustomEmojiFilterBuilder includeAncestorGroups(final Boolean includeAncestorGroups) {
        this.includeAncestorGroups = includeAncestorGroups;
        return this;
    }

    public GitLabGroupCustomEmojiFilter build() {
        return new GitLabGroupCustomEmojiFilter(includeAncestorGroups);
    }
}
