package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

public record GitLabGroupDataTransferFilter(
        @Nullable LocalDate from, @Nullable LocalDate to) {}
