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
class GitLabCdArtifactSourceCreateInputTest {

    private static GitLabCdArtifactSourceCreateInputBuilder valid() {
        return GitLabCdArtifactSourceCreateInputBuilder.builder(ModelCatalogFixtures.cdArtifactSourceCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("serviceId", valid().serviceId(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("sourceRef", valid().sourceRef(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabCdArtifactSourceCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCdArtifactSourceCreateInput input = GitLabCdArtifactSourceCreateInputBuilder.builder()
                .serviceId("x")
                .name("x")
                .sourceRef("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("serviceId", "x"), entry("name", "x"), entry("sourceRef", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCdArtifactSourceCreateInput input = GitLabCdArtifactSourceCreateInputBuilder.builder()
                .clientMutationId("x")
                .serviceId("x")
                .name("x")
                .sourceRef("x")
                .sourceConfig(GitLabJson.of("text"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("serviceId", "x"),
                        entry("name", "x"),
                        entry("sourceRef", "x"),
                        entry("sourceConfig", GitLabJson.of("text")));
    }
}
