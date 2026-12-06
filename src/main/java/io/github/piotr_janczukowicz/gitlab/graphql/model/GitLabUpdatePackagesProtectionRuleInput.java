package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUpdatePackagesProtectionRuleInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String packageNamePattern,
        @Nullable GitLabPackagesProtectionRulePackageType packageType,

        @Experimental @Nullable OptionalNull<GitLabPackagesProtectionRuleAccessLevelForDelete> minimumAccessLevelForDelete,

        @Nullable OptionalNull<GitLabPackagesProtectionRuleAccessLevel> minimumAccessLevelForPush) {
    public GitLabUpdatePackagesProtectionRuleInput {
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("packageNamePattern", packageNamePattern)
                .value("packageType", packageType, GitLabPackagesProtectionRulePackageType::value)
                .clearable(
                        "minimumAccessLevelForDelete",
                        minimumAccessLevelForDelete,
                        GitLabPackagesProtectionRuleAccessLevelForDelete::value)
                .clearable(
                        "minimumAccessLevelForPush",
                        minimumAccessLevelForPush,
                        GitLabPackagesProtectionRuleAccessLevel::value)
                .build();
    }
}
