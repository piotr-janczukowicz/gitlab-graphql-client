package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabOncallParticipantTypeSelector {

    @Nullable String colorPalette();

    @Nullable String colorWeight();

    String id();

    <R extends @Nullable Object> R user(Function<GitLabUserCoreSelector, R> selection);
}
