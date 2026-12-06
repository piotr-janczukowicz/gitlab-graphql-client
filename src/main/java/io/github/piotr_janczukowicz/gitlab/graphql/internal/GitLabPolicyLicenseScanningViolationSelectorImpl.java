package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyLicenseScanningViolationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabPolicyLicenseScanningViolationSelectorImpl implements GitLabPolicyLicenseScanningViolationSelector {

    private final Cursor cursor;

    GitLabPolicyLicenseScanningViolationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> dependencies() {
        return cursor.requiredScalarList("dependencies", LeafType.STRING);
    }

    @Override
    public String license() {
        return cursor.requiredScalar("license", LeafType.STRING);
    }

    @Override
    public @Nullable String url() {
        return cursor.scalar("url", LeafType.STRING);
    }
}
