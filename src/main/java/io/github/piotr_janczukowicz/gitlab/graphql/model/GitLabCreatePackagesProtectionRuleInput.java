package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabCreatePackagesProtectionRuleInput(
        @Nullable String clientMutationId,
        String projectPath,
        String packageNamePattern,
        GitLabPackagesProtectionRulePackageType packageType,
        @Experimental @Nullable GitLabPackagesProtectionRuleAccessLevelForDelete minimumAccessLevelForDelete,
        @Nullable GitLabPackagesProtectionRuleAccessLevel minimumAccessLevelForPush) {
    public GitLabCreatePackagesProtectionRuleInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(packageNamePattern, "packageNamePattern");
        requireNonNull(packageType, "packageType");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("packageNamePattern", packageNamePattern)
                .value("packageType", packageType, GitLabPackagesProtectionRulePackageType::value)
                .value(
                        "minimumAccessLevelForDelete",
                        minimumAccessLevelForDelete,
                        GitLabPackagesProtectionRuleAccessLevelForDelete::value)
                .value(
                        "minimumAccessLevelForPush",
                        minimumAccessLevelForPush,
                        GitLabPackagesProtectionRuleAccessLevel::value)
                .build();
    }
}
