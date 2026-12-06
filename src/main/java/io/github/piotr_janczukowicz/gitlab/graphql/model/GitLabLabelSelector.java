package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabLabelSelector {

    boolean archived();

    String color();

    Instant createdAt();

    @Nullable String description();

    @Nullable String descriptionHtml();

    String id();

    boolean lockOnMerge();

    String textColor();

    String title();

    Instant updatedAt();
}
