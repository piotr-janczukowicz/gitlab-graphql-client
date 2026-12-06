package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestConflictSectionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;

final class GitLabMergeRequestConflictSectionSelectorImpl implements GitLabMergeRequestConflictSectionSelector {

    private final Cursor cursor;

    GitLabMergeRequestConflictSectionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> ourLines() {
        return cursor.requiredScalarList("ourLines", LeafType.STRING);
    }

    @Override
    public String sectionId() {
        return cursor.requiredScalar("sectionId", LeafType.STRING);
    }

    @Override
    public List<String> theirLines() {
        return cursor.requiredScalarList("theirLines", LeafType.STRING);
    }
}
