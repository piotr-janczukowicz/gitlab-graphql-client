package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabReleaseAssetLinkCreateInputTest {

    private static GitLabReleaseAssetLinkCreateInputBuilder valid() {
        return GitLabReleaseAssetLinkCreateInputBuilder.builder(ModelCatalogFixtures.releaseAssetLinkCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("projectPath", valid().projectPath(null)),
                Arguments.of("tagName", valid().tagName(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabReleaseAssetLinkCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabReleaseAssetLinkCreateInput input = GitLabReleaseAssetLinkCreateInputBuilder.builder()
                .name("x")
                .url("x")
                .projectPath("x")
                .tagName("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("name", "x"), entry("url", "x"), entry("projectPath", "x"), entry("tagName", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabReleaseAssetLinkCreateInput input = GitLabReleaseAssetLinkCreateInputBuilder.builder()
                .clientMutationId("x")
                .name("x")
                .url("x")
                .directAssetPath("x")
                .linkType(GitLabReleaseAssetLinkType.OTHER)
                .projectPath("x")
                .tagName("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("name", "x"),
                        entry("url", "x"),
                        entry("directAssetPath", "x"),
                        entry("linkType", "OTHER"),
                        entry("projectPath", "x"),
                        entry("tagName", "x"));
    }
}
