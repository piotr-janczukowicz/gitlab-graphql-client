package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanStatus;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;

final class GitLabScanSelectorImpl implements GitLabScanSelector {

    private final Cursor cursor;

    GitLabScanSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public GitLabScanStatus status() {
        return cursor.requiredScalar("status", LeafType.ofEnum(GitLabScanStatus::of, GitLabScanStatus.CREATED));
    }

    @Override
    public List<String> warnings() {
        return cursor.requiredScalarList("warnings", LeafType.STRING);
    }
}
