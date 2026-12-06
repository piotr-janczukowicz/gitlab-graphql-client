package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDastSiteValidationRevokeInputTest {

    @Test
    void constructor_shouldRefuseNull_whenFullPathIsNull() {
        final GitLabDastSiteValidationRevokeInputBuilder builder = GitLabDastSiteValidationRevokeInputBuilder.builder(
                        ModelCatalogFixtures.dastSiteValidationRevokeInput())
                .fullPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fullPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenNormalizedTargetUrlIsNull() {
        final GitLabDastSiteValidationRevokeInputBuilder builder = GitLabDastSiteValidationRevokeInputBuilder.builder(
                        ModelCatalogFixtures.dastSiteValidationRevokeInput())
                .normalizedTargetUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("normalizedTargetUrl");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabDastSiteValidationRevokeInput input = GitLabDastSiteValidationRevokeInputBuilder.builder()
                .fullPath("x")
                .normalizedTargetUrl("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("fullPath", "x"), entry("normalizedTargetUrl", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabDastSiteValidationRevokeInput input = GitLabDastSiteValidationRevokeInputBuilder.builder()
                .clientMutationId("x")
                .fullPath("x")
                .normalizedTargetUrl("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("fullPath", "x"), entry("normalizedTargetUrl", "x"));
    }
}
