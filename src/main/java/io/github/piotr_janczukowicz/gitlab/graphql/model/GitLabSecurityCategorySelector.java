package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabSecurityCategorySelector {

    @Nullable String description();

    GitLabSecurityCategoryEditableState editableState();

    String id();

    boolean multipleSelection();

    String name();

    <R extends @Nullable Object> List<R> securityAttributes(Function<GitLabSecurityAttributeSelector, R> selection);

    @Nullable GitLabSecurityCategoryTemplateType templateType();
}
