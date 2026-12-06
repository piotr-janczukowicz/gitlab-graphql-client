package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGoogleCloudNodePoolBuilder {

    private String imageType;
    private List<GitLabGoogleCloudNodePoolLabel> labels;
    private String machineType;
    private String name;
    private Integer nodeCount;

    private GitLabGoogleCloudNodePoolBuilder() {}

    public static GitLabGoogleCloudNodePoolBuilder builder() {
        return new GitLabGoogleCloudNodePoolBuilder();
    }

    public static GitLabGoogleCloudNodePoolBuilder builder(final GitLabGoogleCloudNodePool from) {
        return new GitLabGoogleCloudNodePoolBuilder()
                .imageType(from.imageType())
                .labels(from.labels())
                .machineType(from.machineType())
                .name(from.name())
                .nodeCount(from.nodeCount());
    }

    public GitLabGoogleCloudNodePoolBuilder imageType(final String imageType) {
        this.imageType = imageType;
        return this;
    }

    public GitLabGoogleCloudNodePoolBuilder labels(final List<GitLabGoogleCloudNodePoolLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabGoogleCloudNodePoolBuilder machineType(final String machineType) {
        this.machineType = machineType;
        return this;
    }

    public GitLabGoogleCloudNodePoolBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGoogleCloudNodePoolBuilder nodeCount(final Integer nodeCount) {
        this.nodeCount = nodeCount;
        return this;
    }

    public GitLabGoogleCloudNodePool build() {
        return new GitLabGoogleCloudNodePool(imageType, labels, machineType, name, nodeCount);
    }
}
