package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessTokenPermissionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPermissionBoundary;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;

final class GitLabAccessTokenPermissionSelectorImpl implements GitLabAccessTokenPermissionSelector {

    private final Cursor cursor;

    GitLabAccessTokenPermissionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String action() {
        return cursor.requiredScalar("action", LeafType.STRING);
    }

    @Override
    public List<GitLabPermissionBoundary> boundaries() {
        return cursor.requiredScalarList(
                "boundaries", LeafType.ofEnum(GitLabPermissionBoundary::of, GitLabPermissionBoundary.GROUP));
    }

    @Override
    public String category() {
        return cursor.requiredScalar("category", LeafType.STRING);
    }

    @Override
    public String categoryName() {
        return cursor.requiredScalar("categoryName", LeafType.STRING);
    }

    @Override
    public boolean deprecated() {
        return cursor.requiredScalar("deprecated", LeafType.BOOLEAN);
    }

    @Override
    public String description() {
        return cursor.requiredScalar("description", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public List<String> replacedBy() {
        return cursor.requiredScalarList("replacedBy", LeafType.STRING);
    }

    @Override
    public String resource() {
        return cursor.requiredScalar("resource", LeafType.STRING);
    }

    @Override
    public String resourceDescription() {
        return cursor.requiredScalar("resourceDescription", LeafType.STRING);
    }

    @Override
    public String resourceName() {
        return cursor.requiredScalar("resourceName", LeafType.STRING);
    }
}
