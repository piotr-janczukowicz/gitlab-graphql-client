package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabTestCaseSelector {

    @Nullable String attachmentUrl();

    @Nullable String classname();

    @Nullable Double executionTime();

    @Nullable String file();

    @Nullable String name();

    <R extends @Nullable Object> @Nullable R recentFailures(Function<GitLabRecentFailuresSelector, R> selection);

    @Nullable String stackTrace();

    @Nullable GitLabTestCaseStatus status();

    @Nullable String systemOutput();
}
