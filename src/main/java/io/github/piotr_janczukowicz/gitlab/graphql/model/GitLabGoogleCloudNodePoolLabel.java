package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabGoogleCloudNodePoolLabel(String key, String value) {
    public GitLabGoogleCloudNodePoolLabel {
        requireNonNull(key, "key");
        requireNonNull(value, "value");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder().value("key", key).value("value", value).build();
    }
}
