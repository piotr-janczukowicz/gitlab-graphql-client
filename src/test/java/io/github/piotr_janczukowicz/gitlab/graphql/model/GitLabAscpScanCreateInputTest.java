package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAscpScanCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabAscpScanCreateInputBuilder builder = GitLabAscpScanCreateInputBuilder.builder(
                        ModelCatalogFixtures.ascpScanCreateInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenCommitShaIsNull() {
        final GitLabAscpScanCreateInputBuilder builder = GitLabAscpScanCreateInputBuilder.builder(
                        ModelCatalogFixtures.ascpScanCreateInput())
                .commitSha(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("commitSha");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAscpScanCreateInput input = GitLabAscpScanCreateInputBuilder.builder()
                .projectPath("x")
                .commitSha("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("commitSha", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAscpScanCreateInput input = GitLabAscpScanCreateInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .commitSha("x")
                .scanType(GitLabAscpScanType.FULL)
                .baseScanId("x")
                .baseCommitSha("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("commitSha", "x"),
                        entry("scanType", "FULL"),
                        entry("baseScanId", "x"),
                        entry("baseCommitSha", "x"));
    }
}
