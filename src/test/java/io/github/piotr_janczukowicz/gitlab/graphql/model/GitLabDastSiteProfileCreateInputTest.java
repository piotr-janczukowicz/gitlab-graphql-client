package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDastSiteProfileCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProfileNameIsNull() {
        final GitLabDastSiteProfileCreateInputBuilder builder = GitLabDastSiteProfileCreateInputBuilder.builder(
                        ModelCatalogFixtures.dastSiteProfileCreateInput())
                .profileName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("profileName");
    }

    @Test
    void constructor_shouldRefuseNull_whenFullPathIsNull() {
        final GitLabDastSiteProfileCreateInputBuilder builder = GitLabDastSiteProfileCreateInputBuilder.builder(
                        ModelCatalogFixtures.dastSiteProfileCreateInput())
                .fullPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fullPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabDastSiteProfileCreateInput input = GitLabDastSiteProfileCreateInputBuilder.builder()
                .profileName("x")
                .fullPath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("profileName", "x"), entry("fullPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabDastSiteProfileCreateInput input = GitLabDastSiteProfileCreateInputBuilder.builder()
                .clientMutationId("x")
                .profileName("x")
                .targetUrl("x")
                .targetType(GitLabDastTargetTypeEnum.WEBSITE)
                .scanMethod(GitLabDastScanMethodType.WEBSITE)
                .scanFilePath("x")
                .requestHeaders("x")
                .auth(GitLabDastSiteProfileAuthInputBuilder.builder().build())
                .fullPath("x")
                .excludedUrls(List.of("x"))
                .optionalVariables(List.of(GitLabJson.of("text")))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("profileName", "x"),
                        entry("targetUrl", "x"),
                        entry("targetType", "WEBSITE"),
                        entry("scanMethod", "WEBSITE"),
                        entry("scanFilePath", "x"),
                        entry("requestHeaders", "x"),
                        entry("auth", Map.ofEntries()),
                        entry("fullPath", "x"),
                        entry("excludedUrls", List.of("x")),
                        entry("optionalVariables", List.of(GitLabJson.of("text"))));
    }
}
