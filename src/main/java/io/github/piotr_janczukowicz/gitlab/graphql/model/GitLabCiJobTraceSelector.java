package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.math.BigInteger;

public interface GitLabCiJobTraceSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String htmlSummary(GitLabCiJobTraceHtmlSummaryFilter filter);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String htmlSummary();

    BigInteger size();
}
