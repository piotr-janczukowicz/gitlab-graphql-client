package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDastOnDemandScanCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenFullPathIsNull() {
        final GitLabDastOnDemandScanCreateInputBuilder builder = GitLabDastOnDemandScanCreateInputBuilder.builder(
                        ModelCatalogFixtures.dastOnDemandScanCreateInput())
                .fullPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fullPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenDastSiteProfileIdIsNull() {
        final GitLabDastOnDemandScanCreateInputBuilder builder = GitLabDastOnDemandScanCreateInputBuilder.builder(
                        ModelCatalogFixtures.dastOnDemandScanCreateInput())
                .dastSiteProfileId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("dastSiteProfileId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabDastOnDemandScanCreateInput input = GitLabDastOnDemandScanCreateInputBuilder.builder()
                .fullPath("x")
                .dastSiteProfileId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("fullPath", "x"), entry("dastSiteProfileId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabDastOnDemandScanCreateInput input = GitLabDastOnDemandScanCreateInputBuilder.builder()
                .clientMutationId("x")
                .fullPath("x")
                .dastSiteProfileId("x")
                .dastScannerProfileId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("fullPath", "x"),
                        entry("dastSiteProfileId", "x"),
                        entry("dastScannerProfileId", "x"));
    }
}
