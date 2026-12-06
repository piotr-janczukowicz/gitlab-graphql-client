package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiChatQuestionCategorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContextPresetSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabContextPresetSelectorImpl implements GitLabContextPresetSelector {

    private final Cursor cursor;

    GitLabContextPresetSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String aiResourceData() {
        return cursor.scalar("aiResourceData", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> questionCategories(
            final Function<GitLabAiChatQuestionCategorySelector, R> selection) {
        return cursor.list(
                "questionCategories", child -> selection.apply(new GitLabAiChatQuestionCategorySelectorImpl(child)));
    }

    @Override
    public List<String> questions() {
        return cursor.scalarList("questions", LeafType.STRING);
    }
}
