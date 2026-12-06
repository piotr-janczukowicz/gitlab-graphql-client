package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

public interface GitLabCustomSystemDashboardSelector {

    GitLabJson config();

    @Nullable Instant createdAt();

    @Nullable String description();

    List<String> errors();

    String id();

    String name();

    @Nullable String slug();

    boolean system();
}
