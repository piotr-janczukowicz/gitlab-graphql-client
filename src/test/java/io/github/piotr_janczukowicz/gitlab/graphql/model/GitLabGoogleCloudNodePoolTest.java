package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabGoogleCloudNodePoolTest {

    private static GitLabGoogleCloudNodePoolBuilder valid() {
        return GitLabGoogleCloudNodePoolBuilder.builder(ModelCatalogFixtures.googleCloudNodePool());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("imageType", valid().imageType(null)),
                Arguments.of("machineType", valid().machineType(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("nodeCount", valid().nodeCount(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabGoogleCloudNodePoolBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabGoogleCloudNodePool input = GitLabGoogleCloudNodePoolBuilder.builder()
                .imageType("x")
                .machineType("x")
                .name("x")
                .nodeCount(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("imageType", "x"), entry("machineType", "x"), entry("name", "x"), entry("nodeCount", 1));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabGoogleCloudNodePool input = GitLabGoogleCloudNodePoolBuilder.builder()
                .imageType("x")
                .labels(List.of(GitLabGoogleCloudNodePoolLabelBuilder.builder()
                        .key("x")
                        .value("x")
                        .build()))
                .machineType("x")
                .name("x")
                .nodeCount(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("imageType", "x"),
                        entry("labels", List.of(Map.ofEntries(entry("key", "x"), entry("value", "x")))),
                        entry("machineType", "x"),
                        entry("name", "x"),
                        entry("nodeCount", 1));
    }
}
