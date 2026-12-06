package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUpdatePackagesCleanupPolicyInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabUpdatePackagesCleanupPolicyInputBuilder builder =
                GitLabUpdatePackagesCleanupPolicyInputBuilder.builder(
                                ModelCatalogFixtures.updatePackagesCleanupPolicyInput())
                        .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdatePackagesCleanupPolicyInput input = GitLabUpdatePackagesCleanupPolicyInputBuilder.builder()
                .projectPath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdatePackagesCleanupPolicyInput input = GitLabUpdatePackagesCleanupPolicyInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .keepNDuplicatedPackageFiles(GitLabPackagesCleanupKeepDuplicatedPackageFilesEnum.ALL_PACKAGE_FILES)
                .deleteGenericPackagesNotDownloadedInDays(OptionalNull.of(1))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("keepNDuplicatedPackageFiles", "ALL_PACKAGE_FILES"),
                        entry("deleteGenericPackagesNotDownloadedInDays", 1));
    }

    @Test
    void toVariable_shouldSendNull_whenDeleteGenericPackagesNotDownloadedInDaysIsExplicitlyNull() {
        final GitLabUpdatePackagesCleanupPolicyInput input = GitLabUpdatePackagesCleanupPolicyInputBuilder.builder()
                .projectPath("x")
                .deleteGenericPackagesNotDownloadedInDays(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("deleteGenericPackagesNotDownloadedInDays", null);
    }
}
