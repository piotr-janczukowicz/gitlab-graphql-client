package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiModelBoundaryModelSelector {

    String baseModel();

    @Nullable String cost();

    @Nullable String developer();

    @Nullable String developerCountry();

    @Nullable String family();

    String name();

    List<String> providers();

    @Nullable String rule();

    @SuppressWarnings("PMD.LinguisticNaming")
    @Nullable String setBy();

    GitLabAiModelBoundaryModelStatus status();
}
