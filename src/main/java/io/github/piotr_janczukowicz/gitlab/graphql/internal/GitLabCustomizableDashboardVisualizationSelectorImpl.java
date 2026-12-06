package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardVisualizationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;

final class GitLabCustomizableDashboardVisualizationSelectorImpl
        implements GitLabCustomizableDashboardVisualizationSelector {

    private final Cursor cursor;

    GitLabCustomizableDashboardVisualizationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabJson data() {
        return cursor.requiredScalar("data", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public List<String> errors() {
        return cursor.scalarList("errors", LeafType.STRING);
    }

    @Override
    public GitLabJson options() {
        return cursor.requiredScalar("options", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public String slug() {
        return cursor.requiredScalar("slug", LeafType.STRING);
    }

    @Override
    public String type() {
        return cursor.requiredScalar("type", LeafType.STRING);
    }
}
