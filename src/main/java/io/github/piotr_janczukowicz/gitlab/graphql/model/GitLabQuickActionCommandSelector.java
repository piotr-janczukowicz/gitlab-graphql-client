package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import org.jspecify.annotations.Nullable;

public interface GitLabQuickActionCommandSelector {

    List<String> aliases();

    @Nullable String description();

    @Nullable String icon();

    String name();

    List<String> params();

    @Nullable String warning();
}
