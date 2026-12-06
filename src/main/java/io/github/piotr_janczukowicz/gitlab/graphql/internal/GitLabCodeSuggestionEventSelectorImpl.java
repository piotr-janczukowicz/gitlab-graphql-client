package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUsageEventType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodeSuggestionEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCodeSuggestionEventSelectorImpl implements GitLabCodeSuggestionEventSelector {

    private final Cursor cursor;

    GitLabCodeSuggestionEventSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabAiUsageEventType event() {
        return cursor.requiredScalar(
                "event",
                LeafType.ofEnum(GitLabAiUsageEventType::of, GitLabAiUsageEventType.CODE_SUGGESTIONS_REQUESTED));
    }

    @Override
    public @Nullable String language() {
        return cursor.scalar("language", LeafType.STRING);
    }

    @Override
    public @Nullable String suggestionSize() {
        return cursor.scalar("suggestionSize", LeafType.STRING);
    }

    @Override
    public Instant timestamp() {
        return cursor.requiredScalar("timestamp", LeafType.INSTANT);
    }

    @Override
    public @Nullable String uniqueTrackingId() {
        return cursor.scalar("uniqueTrackingId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.requiredObject("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
