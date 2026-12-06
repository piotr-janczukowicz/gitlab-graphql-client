package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastPreScanVerificationCheckType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastPreScanVerificationStepSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabDastPreScanVerificationStepSelectorImpl implements GitLabDastPreScanVerificationStepSelector {

    private final Cursor cursor;

    GitLabDastPreScanVerificationStepSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabDastPreScanVerificationCheckType checkType() {
        return cursor.scalar(
                "checkType",
                LeafType.ofEnum(
                        GitLabDastPreScanVerificationCheckType::of, GitLabDastPreScanVerificationCheckType.CONNECTION));
    }

    @Override
    public List<String> errors() {
        return cursor.scalarList("errors", LeafType.STRING);
    }

    @Deprecated(since = "15.10")
    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public boolean success() {
        return cursor.requiredScalar("success", LeafType.BOOLEAN);
    }
}
