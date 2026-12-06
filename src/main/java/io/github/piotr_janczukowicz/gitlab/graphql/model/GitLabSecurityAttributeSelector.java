package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabSecurityAttributeSelector {

    String color();

    @Nullable String description();

    GitLabSecurityCategoryEditableState editableState();

    String id();

    String name();

    <R extends @Nullable Object> R securityCategory(Function<GitLabSecurityCategorySelector, R> selection);
}
