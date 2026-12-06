package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCdApplicationLinkSelectorImpl implements GitLabCdApplicationLinkSelector {

    private final Cursor cursor;

    GitLabCdApplicationLinkSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R application(final Function<GitLabCdApplicationSelector, R> selection) {
        return cursor.requiredObject(
                "application", child -> selection.apply(new GitLabCdApplicationSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public GitLabCdApplicationLinkType linkType() {
        return cursor.requiredScalar(
                "linkType", LeafType.ofEnum(GitLabCdApplicationLinkType::of, GitLabCdApplicationLinkType.RUNBOOK));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }
}
