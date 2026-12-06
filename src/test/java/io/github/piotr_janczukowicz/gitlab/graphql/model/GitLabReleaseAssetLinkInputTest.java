package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabReleaseAssetLinkInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabReleaseAssetLinkInputBuilder builder = GitLabReleaseAssetLinkInputBuilder.builder(
                        ModelCatalogFixtures.releaseAssetLinkInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitLabReleaseAssetLinkInputBuilder builder = GitLabReleaseAssetLinkInputBuilder.builder(
                        ModelCatalogFixtures.releaseAssetLinkInput())
                .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabReleaseAssetLinkInput input =
                GitLabReleaseAssetLinkInputBuilder.builder().name("x").url("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"), entry("url", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabReleaseAssetLinkInput input = GitLabReleaseAssetLinkInputBuilder.builder()
                .name("x")
                .url("x")
                .directAssetPath("x")
                .linkType(GitLabReleaseAssetLinkType.OTHER)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("name", "x"),
                        entry("url", "x"),
                        entry("directAssetPath", "x"),
                        entry("linkType", "OTHER"));
    }
}
