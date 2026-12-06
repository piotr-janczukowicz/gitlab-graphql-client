package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableResourceLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableResourceLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabIssuableResourceLinkSelectorImpl implements GitLabIssuableResourceLinkSelector {

    private final Cursor cursor;

    GitLabIssuableResourceLinkSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R issue(final Function<GitLabIssueSelector, R> selection) {
        return cursor.requiredObject("issue", child -> selection.apply(new GitLabIssueSelectorImpl(child)));
    }

    @Override
    public String link() {
        return cursor.requiredScalar("link", LeafType.STRING);
    }

    @Override
    public @Nullable String linkText() {
        return cursor.scalar("linkText", LeafType.STRING);
    }

    @Override
    public GitLabIssuableResourceLinkType linkType() {
        return cursor.requiredScalar(
                "linkType",
                LeafType.ofEnum(GitLabIssuableResourceLinkType::of, GitLabIssuableResourceLinkType.GENERAL));
    }
}
