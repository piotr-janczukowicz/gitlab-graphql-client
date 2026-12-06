package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabSubscriptionUsageUserUsageSelector {

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.6")
    @Nullable Double creditsUsed();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.6")
    @Nullable Double monthlyCommitmentCreditsUsed();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.6")
    @Nullable Double monthlyWaiverCreditsUsed();

    @Nullable Double nonBillableCreditsUsed();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.6")
    @Nullable Double overageCreditsUsed();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.6")
    @Nullable Double paidTierTrialCreditsUsed();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.6")
    @Nullable Double totalCredits();

    @Nullable Double totalCreditsUsed();
}
