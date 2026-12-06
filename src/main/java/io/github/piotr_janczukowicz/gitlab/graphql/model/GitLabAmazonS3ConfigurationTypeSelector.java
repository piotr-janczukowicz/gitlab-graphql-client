package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabAmazonS3ConfigurationTypeSelector {

    String accessKeyXid();

    boolean active();

    String awsRegion();

    String bucketName();

    <R extends @Nullable Object> R group(Function<GitLabGroupSelector, R> selection);

    String id();

    String name();
}
