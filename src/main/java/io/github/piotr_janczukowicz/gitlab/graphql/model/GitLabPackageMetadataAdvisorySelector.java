package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabPackageMetadataAdvisorySelector {

    String advisoryXid();

    <R extends @Nullable Object> List<R> affectedPackages(
            Function<GitLabPackageMetadataAffectedPackageSelector, R> selection);

    Instant createdAt();

    @Nullable String cve();

    @Nullable String cvssV2();

    @Nullable String cvssV3();

    @Nullable String cvssV4();

    @Nullable String description();

    String id();

    <R extends @Nullable Object> List<R> identifiers(
            Function<GitLabPackageMetadataAdvisoryIdentifierSelector, R> selection);

    LocalDate publishedDate();

    GitLabPackageMetadataAdvisorySource sourceXid();

    @Nullable String title();

    Instant updatedAt();

    List<String> urls();
}
