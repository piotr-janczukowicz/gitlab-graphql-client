package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAdvisorySyncSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAdvisorySyncState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAdvisorySyncStatusPurlTypesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAdvisorySyncStatusPurlTypesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAdvisorySyncStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPackageMetadataAdvisorySyncStatusSelectorImpl
        implements GitLabPackageMetadataAdvisorySyncStatusSelector {

    private final Cursor cursor;

    GitLabPackageMetadataAdvisorySyncStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> purlTypes(
            final GitLabPackageMetadataAdvisorySyncStatusPurlTypesFilter filter,
            final Function<GitLabPackageMetadataAdvisorySyncSelector, R> selection) {
        requireNonNull(filter, "filter");
        return cursor.requiredList(
                "purlTypes",
                child -> selection.apply(new GitLabPackageMetadataAdvisorySyncSelectorImpl(child)),
                Argument.of(
                        "status",
                        "[PackageMetadataAdvisorySyncState!]",
                        filter.status(),
                        GitLabPackageMetadataAdvisorySyncState::value));
    }

    @Override
    public <R extends @Nullable Object> List<R> purlTypes(
            final Function<GitLabPackageMetadataAdvisorySyncSelector, R> selection) {
        return purlTypes(
                GitLabPackageMetadataAdvisorySyncStatusPurlTypesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public boolean syncedRecently() {
        return cursor.requiredScalar("syncedRecently", LeafType.BOOLEAN);
    }
}
