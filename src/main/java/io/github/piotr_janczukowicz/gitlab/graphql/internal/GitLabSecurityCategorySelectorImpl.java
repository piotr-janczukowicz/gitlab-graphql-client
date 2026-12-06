package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityAttributeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityCategoryEditableState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityCategorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityCategoryTemplateType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityCategorySelectorImpl implements GitLabSecurityCategorySelector {

    private final Cursor cursor;

    GitLabSecurityCategorySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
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
    public boolean multipleSelection() {
        return cursor.requiredScalar("multipleSelection", LeafType.BOOLEAN);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> securityAttributes(
            final Function<GitLabSecurityAttributeSelector, R> selection) {
        return cursor.list(
                "securityAttributes", child -> selection.apply(new GitLabSecurityAttributeSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabSecurityCategoryTemplateType templateType() {
        return cursor.scalar(
                "templateType",
                LeafType.ofEnum(
                        GitLabSecurityCategoryTemplateType::of, GitLabSecurityCategoryTemplateType.BUSINESS_IMPACT));
    }
}
