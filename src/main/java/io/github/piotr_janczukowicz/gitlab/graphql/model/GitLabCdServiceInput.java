package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCdServiceInput(
        String name, @Nullable String description, @Nullable List<GitLabCdArtifactSourceInput> artifactSources) {
    public GitLabCdServiceInput {
        requireNonNull(name, "name");
        artifactSources = ListUtils.copy(artifactSources);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("name", name)
                .value("description", description)
                .values("artifactSources", artifactSources, GitLabCdArtifactSourceInput::toVariable)
                .build();
    }
}
