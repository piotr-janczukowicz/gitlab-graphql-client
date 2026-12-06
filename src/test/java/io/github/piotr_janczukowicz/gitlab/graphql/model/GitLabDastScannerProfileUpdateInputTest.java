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
class GitLabDastScannerProfileUpdateInputTest {

    private static GitLabDastScannerProfileUpdateInputBuilder valid() {
        return GitLabDastScannerProfileUpdateInputBuilder.builder(ModelCatalogFixtures.dastScannerProfileUpdateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("id", valid().id(null)),
                Arguments.of("profileName", valid().profileName(null)),
                Arguments.of("spiderTimeout", valid().spiderTimeout(null)),
                Arguments.of("targetTimeout", valid().targetTimeout(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabDastScannerProfileUpdateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabDastScannerProfileUpdateInput input = GitLabDastScannerProfileUpdateInputBuilder.builder()
                .id("x")
                .profileName("x")
                .spiderTimeout(1)
                .targetTimeout(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("id", "x"),
                        entry("profileName", "x"),
                        entry("spiderTimeout", 1),
                        entry("targetTimeout", 1));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabDastScannerProfileUpdateInput input = GitLabDastScannerProfileUpdateInputBuilder.builder()
                .clientMutationId("x")
                .fullPath("x")
                .id("x")
                .profileName("x")
                .spiderTimeout(1)
                .targetTimeout(1)
                .scanType(GitLabDastScanTypeEnum.PASSIVE)
                .useAjaxSpider(true)
                .showDebugMessages(true)
                .tagList(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("fullPath", "x"),
                        entry("id", "x"),
                        entry("profileName", "x"),
                        entry("spiderTimeout", 1),
                        entry("targetTimeout", 1),
                        entry("scanType", "PASSIVE"),
                        entry("useAjaxSpider", true),
                        entry("showDebugMessages", true),
                        entry("tagList", List.of("x")));
    }
}
