package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabGoogleCloudNodePool(
        String imageType,
        @Nullable List<GitLabGoogleCloudNodePoolLabel> labels,
        String machineType,
        String name,
        Integer nodeCount) {
    public GitLabGoogleCloudNodePool {
        requireNonNull(imageType, "imageType");
        labels = ListUtils.copy(labels);
        requireNonNull(machineType, "machineType");
        requireNonNull(name, "name");
        requireNonNull(nodeCount, "nodeCount");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("imageType", imageType)
                .values("labels", labels, GitLabGoogleCloudNodePoolLabel::toVariable)
                .value("machineType", machineType)
                .value("name", name)
                .value("nodeCount", nodeCount)
                .build();
    }
}
