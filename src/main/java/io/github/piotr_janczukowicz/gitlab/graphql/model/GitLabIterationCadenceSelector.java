package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

public interface GitLabIterationCadenceSelector {

    @Nullable Boolean active();

    @Nullable Boolean automatic();

    @Nullable String description();

    @Nullable Integer durationInWeeks();

    String id();

    @Nullable Integer iterationsInAdvance();

    boolean rollOver();

    @Nullable LocalDate startDate();

    String title();
}
