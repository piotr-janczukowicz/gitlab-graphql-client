package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabFixPipelineUserMetricsSelector {

    @Nullable Integer fixPipelineSuggestionAppliedEventCount();

    @Nullable Integer fixPipelineSuggestionPostedEventCount();

    @Nullable LocalDate lastDuoActivityOn();

    @Nullable Integer totalEventCount();
}
