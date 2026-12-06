package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.math.BigInteger;
import org.jspecify.annotations.Nullable;

public interface GitLabEpicDescendantWeightsSelector {

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "16.6")
    @Nullable Integer closedIssues();

    @Nullable BigInteger closedIssuesTotal();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "16.6")
    @Nullable Integer openedIssues();

    @Nullable BigInteger openedIssuesTotal();
}
