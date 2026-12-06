package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAdditionalContextSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiMessageExtrasSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiMessageExtrasSelectorImpl implements GitLabAiMessageExtrasSelector {

    private final Cursor cursor;

    GitLabAiMessageExtrasSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> additionalContext(
            final Function<GitLabAiAdditionalContextSelector, R> selection) {
        return cursor.list(
                "additionalContext", child -> selection.apply(new GitLabAiAdditionalContextSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean hasFeedback() {
        return cursor.scalar("hasFeedback", LeafType.BOOLEAN);
    }

    @Override
    public List<GitLabJson> sources() {
        return cursor.scalarList("sources", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }
}
