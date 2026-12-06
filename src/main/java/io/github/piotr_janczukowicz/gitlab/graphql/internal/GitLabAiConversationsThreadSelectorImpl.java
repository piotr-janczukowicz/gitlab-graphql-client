package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiConversationsThreadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiConversationsThreadsConversationType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabAiConversationsThreadSelectorImpl implements GitLabAiConversationsThreadSelector {

    private final Cursor cursor;

    GitLabAiConversationsThreadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabAiConversationsThreadsConversationType conversationType() {
        return cursor.requiredScalar(
                "conversationType",
                LeafType.ofEnum(
                        GitLabAiConversationsThreadsConversationType::of,
                        GitLabAiConversationsThreadsConversationType.DUO_CHAT_LEGACY));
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
    public Instant lastUpdatedAt() {
        return cursor.requiredScalar("lastUpdatedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String title() {
        return cursor.scalar("title", LeafType.STRING);
    }
}
