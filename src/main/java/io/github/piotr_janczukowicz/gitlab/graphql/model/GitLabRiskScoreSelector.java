package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabRiskScoreSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> byProject(
            Paging paging, Function<GitLabRiskScoreByProjectSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R factors(Function<GitLabRiskFactorsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Integer projectCount();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    GitLabRiskRating rating();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    double score();
}
