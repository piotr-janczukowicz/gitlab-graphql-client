package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiInstanceUsageEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUsageEventType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiInstanceUsageEventSelectorImpl implements GitLabAiInstanceUsageEventSelector {

    private final Cursor cursor;

    GitLabAiInstanceUsageEventSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabAiUsageEventType event() {
        return cursor.requiredScalar(
                "event",
                LeafType.ofEnum(GitLabAiUsageEventType::of, GitLabAiUsageEventType.CODE_SUGGESTIONS_REQUESTED));
    }

    @Override
    public @Nullable GitLabJson extras() {
        return cursor.scalar("extras", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public @Nullable String namespacePath() {
        return cursor.scalar("namespacePath", LeafType.STRING);
    }

    @Override
    public Instant timestamp() {
        return cursor.requiredScalar("timestamp", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.requiredObject("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
