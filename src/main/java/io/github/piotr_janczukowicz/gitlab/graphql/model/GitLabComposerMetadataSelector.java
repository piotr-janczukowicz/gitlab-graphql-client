package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabComposerMetadataSelector {

    <R extends @Nullable Object> R composerJson(Function<GitLabPackageComposerJsonTypeSelector, R> selection);

    String targetSha();
}
