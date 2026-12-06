package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiChatQuestionCategorySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;

final class GitLabAiChatQuestionCategorySelectorImpl implements GitLabAiChatQuestionCategorySelector {

    private final Cursor cursor;

    GitLabAiChatQuestionCategorySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean contextual() {
        return cursor.requiredScalar("contextual", LeafType.BOOLEAN);
    }

    @Override
    public String key() {
        return cursor.requiredScalar("key", LeafType.STRING);
    }

    @Override
    public List<String> questions() {
        return cursor.requiredScalarList("questions", LeafType.STRING);
    }

    @Override
    public String title() {
        return cursor.requiredScalar("title", LeafType.STRING);
    }
}
