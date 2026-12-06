package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCdArtifactSourceInput(
        String name, String sourceRef, @Nullable GitLabJson sourceConfig) {
    public GitLabCdArtifactSourceInput {
        requireNonNull(name, "name");
        requireNonNull(sourceRef, "sourceRef");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("name", name)
                .value("sourceRef", sourceRef)
                .value("sourceConfig", sourceConfig)
                .build();
    }
}
