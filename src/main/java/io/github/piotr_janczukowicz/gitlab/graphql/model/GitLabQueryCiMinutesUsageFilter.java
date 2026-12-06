package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

public record GitLabQueryCiMinutesUsageFilter(
        @Nullable String namespaceId, @Nullable LocalDate date) {}
