package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityAttributeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityCategoryEditableState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityCategorySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityAttributeSelectorImpl implements GitLabSecurityAttributeSelector {

    private final Cursor cursor;

    GitLabSecurityAttributeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String color() {
        return cursor.requiredScalar("color", LeafType.STRING);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public GitLabSecurityCategoryEditableState editableState() {
        return cursor.requiredScalar(
                "editableState",
                LeafType.ofEnum(GitLabSecurityCategoryEditableState::of, GitLabSecurityCategoryEditableState.LOCKED));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R securityCategory(
            final Function<GitLabSecurityCategorySelector, R> selection) {
        return cursor.requiredObject(
                "securityCategory", child -> selection.apply(new GitLabSecurityCategorySelectorImpl(child)));
    }
}
