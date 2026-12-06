package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAdditionalContextCategory;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAdditionalContextSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabAiAdditionalContextSelectorImpl implements GitLabAiAdditionalContextSelector {

    private final Cursor cursor;

    GitLabAiAdditionalContextSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabAiAdditionalContextCategory category() {
        return cursor.requiredScalar(
                "category",
                LeafType.ofEnum(GitLabAiAdditionalContextCategory::of, GitLabAiAdditionalContextCategory.FILE));
    }

    @Override
    public String content() {
        return cursor.requiredScalar("content", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabJson metadata() {
        return cursor.scalar("metadata", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }
}
