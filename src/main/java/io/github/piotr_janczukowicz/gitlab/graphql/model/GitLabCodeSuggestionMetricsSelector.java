package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCodeSuggestionMetricsSelector {

    @Nullable Integer acceptedCount();

    @Nullable Integer acceptedLinesOfCode();

    @Nullable Integer contributorsCount();

    List<String> ideNames();

    List<String> languages();

    @Nullable Integer shownCount();

    @Nullable Integer shownLinesOfCode();
}
