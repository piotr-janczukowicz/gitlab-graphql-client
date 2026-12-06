package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDiffPositionSelector {

    <R extends @Nullable Object> R diffRefs(Function<GitLabDiffRefsSelector, R> selection);

    String filePath();

    @Nullable Integer height();

    @Nullable Integer newLine();

    @Nullable String newPath();

    @Nullable Integer oldLine();

    @Nullable String oldPath();

    GitLabDiffPositionType positionType();

    @Nullable Integer width();

    @Nullable Integer x();

    @Nullable Integer y();
}
