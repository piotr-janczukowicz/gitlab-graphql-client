package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUpdatePackagesCleanupPolicyInput(
        @Nullable String clientMutationId,
        String projectPath,
        @Nullable GitLabPackagesCleanupKeepDuplicatedPackageFilesEnum keepNDuplicatedPackageFiles,
        @Experimental @Nullable OptionalNull<Integer> deleteGenericPackagesNotDownloadedInDays) {
    public GitLabUpdatePackagesCleanupPolicyInput {
        requireNonNull(projectPath, "projectPath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value(
                        "keepNDuplicatedPackageFiles",
                        keepNDuplicatedPackageFiles,
                        GitLabPackagesCleanupKeepDuplicatedPackageFilesEnum::value)
                .clearable("deleteGenericPackagesNotDownloadedInDays", deleteGenericPackagesNotDownloadedInDays)
                .build();
    }
}
