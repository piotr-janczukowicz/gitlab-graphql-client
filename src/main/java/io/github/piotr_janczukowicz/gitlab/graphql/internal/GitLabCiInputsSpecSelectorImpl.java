package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsSpecSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsValue;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiInputsSpecSelectorImpl implements GitLabCiInputsSpecSelector {

    private final Cursor cursor;

    GitLabCiInputsSpecSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabCiInputsValue defaultValue() {
        return cursor.scalar("default", LeafType.ofValueUnion(GitLabCiInputsValue.class, GitLabCiInputsValue.of("")));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabCiInputsValue options() {
        return cursor.scalar("options", LeafType.ofValueUnion(GitLabCiInputsValue.class, GitLabCiInputsValue.of("")));
    }

    @Override
    public @Nullable String regex() {
        return cursor.scalar("regex", LeafType.STRING);
    }

    @Override
    public boolean required() {
        return cursor.requiredScalar("required", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> List<R> rules(final Function<GitLabCiInputsRuleSelector, R> selection) {
        return cursor.list("rules", child -> selection.apply(new GitLabCiInputsRuleSelectorImpl(child)));
    }

    @Override
    public GitLabCiInputsType type() {
        return cursor.requiredScalar("type", LeafType.ofEnum(GitLabCiInputsType::of, GitLabCiInputsType.ARRAY));
    }
}
