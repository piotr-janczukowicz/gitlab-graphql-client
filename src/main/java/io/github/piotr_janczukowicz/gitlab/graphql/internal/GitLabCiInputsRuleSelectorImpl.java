package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsConditionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsValue;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiInputsRuleSelectorImpl implements GitLabCiInputsRuleSelector {

    private final Cursor cursor;

    GitLabCiInputsRuleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R conditionTree(
            final Function<GitLabCiInputsConditionSelector, R> selection) {
        return cursor.object("conditionTree", child -> selection.apply(new GitLabCiInputsConditionSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabCiInputsValue defaultValue() {
        return cursor.scalar("default", LeafType.ofValueUnion(GitLabCiInputsValue.class, GitLabCiInputsValue.of("")));
    }

    @Override
    public @Nullable String ifValue() {
        return cursor.scalar("if", LeafType.STRING);
    }

    @Override
    public List<GitLabCiInputsValue> options() {
        return cursor.scalarList(
                "options", LeafType.ofValueUnion(GitLabCiInputsValue.class, GitLabCiInputsValue.of("")));
    }
}
