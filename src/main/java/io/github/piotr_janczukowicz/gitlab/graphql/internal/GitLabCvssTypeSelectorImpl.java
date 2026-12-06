package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCvssSeverity;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCvssTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabCvssTypeSelectorImpl implements GitLabCvssTypeSelector {

    private final Cursor cursor;

    GitLabCvssTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public double baseScore() {
        return cursor.requiredScalar("baseScore", LeafType.FLOAT);
    }

    @Override
    public double overallScore() {
        return cursor.requiredScalar("overallScore", LeafType.FLOAT);
    }

    @Override
    public GitLabCvssSeverity severity() {
        return cursor.requiredScalar("severity", LeafType.ofEnum(GitLabCvssSeverity::of, GitLabCvssSeverity.NONE));
    }

    @Override
    public String vector() {
        return cursor.requiredScalar("vector", LeafType.STRING);
    }

    @Override
    public String vendor() {
        return cursor.requiredScalar("vendor", LeafType.STRING);
    }

    @Override
    public double version() {
        return cursor.requiredScalar("version", LeafType.FLOAT);
    }
}
