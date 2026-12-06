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
class GitLabDastProfileCreateInputTest {

    private static GitLabDastProfileCreateInputBuilder valid() {
        return GitLabDastProfileCreateInputBuilder.builder(ModelCatalogFixtures.dastProfileCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("fullPath", valid().fullPath(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("dastSiteProfileId", valid().dastSiteProfileId(null)),
                Arguments.of("dastScannerProfileId", valid().dastScannerProfileId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabDastProfileCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabDastProfileCreateInput input = GitLabDastProfileCreateInputBuilder.builder()
                .fullPath("x")
                .name("x")
                .dastSiteProfileId("x")
                .dastScannerProfileId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("fullPath", "x"),
                        entry("name", "x"),
                        entry("dastSiteProfileId", "x"),
                        entry("dastScannerProfileId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabDastProfileCreateInput input = GitLabDastProfileCreateInputBuilder.builder()
                .clientMutationId("x")
                .fullPath("x")
                .dastProfileSchedule(
                        GitLabDastProfileScheduleInputBuilder.builder().build())
                .name("x")
                .description("x")
                .branchName("x")
                .dastSiteProfileId("x")
                .dastScannerProfileId("x")
                .runAfterCreate(true)
                .tagList(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("fullPath", "x"),
                        entry("dastProfileSchedule", Map.ofEntries()),
                        entry("name", "x"),
                        entry("description", "x"),
                        entry("branchName", "x"),
                        entry("dastSiteProfileId", "x"),
                        entry("dastScannerProfileId", "x"),
                        entry("runAfterCreate", true),
                        entry("tagList", List.of("x")));
    }
}
