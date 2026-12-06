package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCoverageFuzzingCorpusSelector {

    String id();

    <R extends @Nullable Object> R packageValue(Function<GitLabPackageDetailsTypeSelector, R> selection);
}
