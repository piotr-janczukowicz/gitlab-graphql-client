package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLicenseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyDismissalSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabLicenseSelectorImpl implements GitLabLicenseSelector {

    private final Cursor cursor;

    GitLabLicenseSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> policyViolations(
            final Function<GitLabPolicyDismissalSelector, R> selection) {
        return cursor.list("policyViolations", child -> selection.apply(new GitLabPolicyDismissalSelectorImpl(child)));
    }

    @Override
    public @Nullable String spdxIdentifier() {
        return cursor.scalar("spdxIdentifier", LeafType.STRING);
    }

    @Override
    public @Nullable String url() {
        return cursor.scalar("url", LeafType.STRING);
    }
}
