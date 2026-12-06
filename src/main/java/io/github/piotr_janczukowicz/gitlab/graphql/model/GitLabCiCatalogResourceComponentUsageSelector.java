package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

public interface GitLabCiCatalogResourceComponentUsageSelector {

    @Nullable LocalDate lastUsedDate();

    @Nullable String name();

    @Nullable String version();
}
