package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDastProfileSelector {

    <R extends @Nullable Object> @Nullable R branch(Function<GitLabDastProfileBranchSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dastPreScanVerification(
            Function<GitLabDastPreScanVerificationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dastProfileSchedule(
            Function<GitLabDastProfileScheduleSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dastScannerProfile(
            Function<GitLabDastScannerProfileSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dastSiteProfile(Function<GitLabDastSiteProfileSelector, R> selection);

    @Nullable String description();

    @Nullable String editPath();

    String id();

    @Nullable String name();

    List<String> tagList();
}
