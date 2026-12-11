package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAdvisoryIdentifierSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAdvisorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAdvisorySource;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAffectedPackageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPackageMetadataAdvisorySelectorImpl implements GitLabPackageMetadataAdvisorySelector {

    private final Cursor cursor;

    GitLabPackageMetadataAdvisorySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String advisoryXid() {
        return cursor.requiredScalar("advisoryXid", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> affectedPackages(
            final Function<GitLabPackageMetadataAffectedPackageSelector, R> selection) {
        return cursor.requiredList(
                "affectedPackages",
                child -> selection.apply(new GitLabPackageMetadataAffectedPackageSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String cve() {
        return cursor.scalar("cve", LeafType.STRING);
    }

    @Override
    public @Nullable String cvssV2() {
        return cursor.scalar("cvssV2", LeafType.STRING);
    }

    @Override
    public @Nullable String cvssV3() {
        return cursor.scalar("cvssV3", LeafType.STRING);
    }

    @Override
    public @Nullable String cvssV4() {
        return cursor.scalar("cvssV4", LeafType.STRING);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> identifiers(
            final Function<GitLabPackageMetadataAdvisoryIdentifierSelector, R> selection) {
        return cursor.requiredList(
                "identifiers",
                child -> selection.apply(new GitLabPackageMetadataAdvisoryIdentifierSelectorImpl(child)));
    }

    @Override
    public LocalDate publishedDate() {
        return cursor.requiredScalar("publishedDate", LeafType.LOCAL_DATE);
    }

    @Override
    public GitLabPackageMetadataAdvisorySource sourceXid() {
        return cursor.requiredScalar(
                "sourceXid",
                LeafType.ofEnum(GitLabPackageMetadataAdvisorySource::of, GitLabPackageMetadataAdvisorySource.GLAD));
    }

    @Override
    public @Nullable String title() {
        return cursor.scalar("title", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public List<String> urls() {
        return cursor.scalarList("urls", LeafType.STRING);
    }
}
