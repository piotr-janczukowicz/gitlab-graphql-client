package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabComplianceRequirementsControlInput(
        String name,
        @Nullable String expression,
        @Nullable String controlType,
        @Nullable String externalControlName,
        @Nullable String externalUrl,
        @Nullable String secretToken,
        @Nullable Boolean pingEnabled) {
    public GitLabComplianceRequirementsControlInput {
        requireNonNull(name, "name");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code secretToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabComplianceRequirementsControlInput[name=" + name + ", expression=" + expression + ", controlType="
                + controlType + ", externalControlName=" + externalControlName + ", externalUrl=" + externalUrl
                + ", secretToken=<redacted>, pingEnabled=" + pingEnabled + "]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("name", name)
                .value("expression", expression)
                .value("controlType", controlType)
                .value("externalControlName", externalControlName)
                .value("externalUrl", externalUrl)
                .value("secretToken", secretToken)
                .value("pingEnabled", pingEnabled)
                .build();
    }
}
